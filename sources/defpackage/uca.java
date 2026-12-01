package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class uca extends m8 {
    public boolean A;
    public rca B;
    public yba C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public oca o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public f56 t;
    public View u;
    public qb9 v;
    public a86 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override
    public void dismiss() {
        if (this.A) {
            return;
        }
        rca rcaVar = this.B;
        if (rcaVar != null && rcaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new gi8(this, (WindowManager) this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, ov1 ov1Var, he heVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.y) {
            if (tL_sendAsPeer.premium_required && !yfc.h(yfc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.B == null) {
                    this.B = new rca(this, context);
                }
                yba ybaVar = this.C;
                if (ybaVar != null) {
                    gl.r(ybaVar);
                }
                if (this.B.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    gl.t3(windowManager, this.B, layoutParams);
                    windowManager.addView(this.B, layoutParams);
                }
                if (ov1Var != null) {
                    rca rcaVar = this.B;
                    mv1 mv1Var = ov1Var.Da;
                    yba ybaVar2 = new yba(this, ov1Var, (byte) 2);
                    ?? t21Var = new t21(context, mv1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    ne0 ne0Var = t21Var.a;
                    ne0Var.setImageDrawable(drawable);
                    int themedColor = t21Var.getThemedColor(zsb.yj);
                    t21Var.c = themedColor;
                    ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    t21Var.b.setText(gl.T2(ue6.M0(2131745375, null)));
                    f31 f31Var = new f31(mv1Var, context, true);
                    f31Var.e(ue6.M0(2131745374, null));
                    f31Var.b = ybaVar2;
                    t21Var.setButton(f31Var);
                    h31 f = h31.f(rcaVar, t21Var, 1500);
                    f.e.addCallback(new sca(this, f));
                    f.j();
                }
                yba ybaVar3 = new yba(this, windowManager, (byte) 3);
                this.C = ybaVar3;
                gl.e3(ybaVar3, 2500L);
                return;
            }
            this.y = true;
            qb9 qb9Var = this.v;
            tca tcaVar = (tca) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) heVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) heVar.c;
            fg7 fg7Var = (fg7) heVar.d;
            int i2 = ChatActivityEnterView.X7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.H2(true);
            mz1 mz1Var = chatActivityEnterView.O3;
            if (mz1Var == null || !mz1Var.E0(bh3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = bh3.n(peer);
                TLRPC.ChatFull N0 = fg7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = fg7Var.y1(n);
                    fg7Var.getMessagesStorage().P1(N0, false);
                    fg7Var.getNotificationCenter().k(kr7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = fg7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = fg7Var.j1(n);
                fg7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new oa7(fg7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            sqa sqaVar = tcaVar.a;
            boolean isSelected = sqaVar.isSelected();
            sqaVar.getLocationInWindow(iArr);
            sqaVar.a(true, true);
            sqa sqaVar2 = new sqa(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    sqaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = fg7Var.X1(Long.valueOf(j4))) != null) {
                    sqaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < qb9Var.getChildCount(); i3++) {
                View childAt = qb9Var.getChildAt(i3);
                if ((childAt instanceof tca) && childAt != tcaVar) {
                    ((tca) childAt).a.a(false, true);
                }
            }
            po1 po1Var = new po1(chatActivityEnterView, sqaVar2, iArr, tcaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            gl.e3(po1Var, j3);
        }
    }

    public final void l(qua... quaVarArr) {
        oca ocaVar = this.o;
        f56 f56Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((qua) obj).d();
        }
        arrayList.clear();
        f56Var.setPivotX(gl.M(8.0f));
        f56Var.setPivotY(f56Var.getMeasuredHeight() - gl.M(8.0f));
        ocaVar.setPivotX(0.0f);
        ocaVar.setPivotY(0.0f);
        f56Var.setScaleX(1.0f);
        f56Var.setScaleY(1.0f);
        ocaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        qua quaVar = new qua(f56Var, qua.q);
        quaVar.m = pp1.j(0.25f, 750.0f, 1.0f);
        quaVar.b(new yt3(this) {
            public final uca b;

            {
                this.b = this;
            }

            @Override
            public final void a(qua quaVar2, float f, float f2) {
                byte b = r2;
                uca ucaVar = this.b;
                switch (b) {
                    case 0:
                        ucaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ucaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        qua quaVar2 = new qua(f56Var, qua.r);
        quaVar2.m = pp1.j(0.25f, 750.0f, 1.0f);
        boolean z = true;
        quaVar2.b(new yt3(this) {
            public final uca b;

            {
                this.b = this;
            }

            @Override
            public final void a(qua quaVar22, float f, float f2) {
                byte b = r2;
                uca ucaVar = this.b;
                switch (b) {
                    case 0:
                        ucaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ucaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        wt3 wt3Var = qua.v;
        qua quaVar3 = new qua(f56Var, wt3Var);
        quaVar3.m = pp1.j(0.0f, 750.0f, 1.0f);
        qua quaVar4 = new qua(ocaVar, wt3Var);
        quaVar4.m = pp1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(quaVar, quaVar2, quaVar3, quaVar4));
        for (qua quaVar5 : quaVarArr) {
            if (quaVar5 != null) {
                arrayList3.add(quaVar5);
            }
        }
        if (quaVarArr.length <= 0) {
            z = false;
        }
        this.q = z;
        ((qua) arrayList3.get(0)).a(new tw0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            qua quaVar6 = (qua) obj2;
            arrayList.add(quaVar6);
            quaVar6.a(new j21(this, quaVar6, (byte) 5));
            quaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
