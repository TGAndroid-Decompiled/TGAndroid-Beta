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
public abstract class mda extends m8 {
    public boolean A;
    public jda B;
    public jca C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public gda o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public z56 t;
    public View u;
    public lc9 v;
    public u86 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override
    public void dismiss() {
        if (this.A) {
            return;
        }
        jda jdaVar = this.B;
        if (jdaVar != null && jdaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new zi8(this, (WindowManager) this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, bw1 bw1Var, pe peVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.y) {
            if (tL_sendAsPeer.premium_required && !xgc.h(xgc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.B == null) {
                    this.B = new jda(this, context);
                }
                jca jcaVar = this.C;
                if (jcaVar != null) {
                    ol.r(jcaVar);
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
                    ol.t3(windowManager, this.B, layoutParams);
                    windowManager.addView(this.B, layoutParams);
                }
                if (bw1Var != null) {
                    jda jdaVar = this.B;
                    zv1 zv1Var = bw1Var.Da;
                    jca jcaVar2 = new jca(this, bw1Var, (byte) 3);
                    ?? f31Var = new f31(context, zv1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    af0 af0Var = f31Var.a;
                    af0Var.setImageDrawable(drawable);
                    int themedColor = f31Var.getThemedColor(wtb.yj);
                    f31Var.c = themedColor;
                    af0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    f31Var.b.setText(ol.T2(of6.M0(2131745370, null)));
                    r31 r31Var = new r31(zv1Var, context, true);
                    r31Var.e(of6.M0(2131745369, null));
                    r31Var.b = jcaVar2;
                    f31Var.setButton(r31Var);
                    t31 f = t31.f(jdaVar, f31Var, 1500);
                    f.e.addCallback(new kda(this, f));
                    f.j();
                }
                jca jcaVar3 = new jca(this, windowManager, (byte) 4);
                this.C = jcaVar3;
                ol.e3(jcaVar3, 2500L);
                return;
            }
            this.y = true;
            lc9 lc9Var = this.v;
            lda ldaVar = (lda) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) peVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) peVar.c;
            yg7 yg7Var = (yg7) peVar.d;
            int i2 = ChatActivityEnterView.Y7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.H2(true);
            zz1 zz1Var = chatActivityEnterView.O3;
            if (zz1Var == null || !zz1Var.F0(uh3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = uh3.n(peer);
                TLRPC.ChatFull N0 = yg7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = yg7Var.y1(n);
                    yg7Var.getMessagesStorage().P1(N0, false);
                    yg7Var.getNotificationCenter().k(ds7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = yg7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = yg7Var.j1(n);
                yg7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new gb7(yg7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            lra lraVar = ldaVar.a;
            boolean isSelected = lraVar.isSelected();
            lraVar.getLocationInWindow(iArr);
            lraVar.a(true, true);
            lra lraVar2 = new lra(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = yg7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    lraVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = yg7Var.X1(Long.valueOf(j4))) != null) {
                    lraVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < lc9Var.getChildCount(); i3++) {
                View childAt = lc9Var.getChildAt(i3);
                if ((childAt instanceof lda) && childAt != ldaVar) {
                    ((lda) childAt).a.a(false, true);
                }
            }
            cp1 cp1Var = new cp1(chatActivityEnterView, lraVar2, iArr, ldaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            ol.e3(cp1Var, j3);
        }
    }

    public final void l(mva... mvaVarArr) {
        gda gdaVar = this.o;
        z56 z56Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((mva) obj).d();
        }
        arrayList.clear();
        z56Var.setPivotX(ol.M(8.0f));
        z56Var.setPivotY(z56Var.getMeasuredHeight() - ol.M(8.0f));
        gdaVar.setPivotX(0.0f);
        gdaVar.setPivotY(0.0f);
        z56Var.setScaleX(1.0f);
        z56Var.setScaleY(1.0f);
        gdaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        mva mvaVar = new mva(z56Var, mva.q);
        mvaVar.m = cq1.j(0.25f, 750.0f, 1.0f);
        mvaVar.b(new su3(this) {
            public final mda b;

            {
                this.b = this;
            }

            @Override
            public final void a(mva mvaVar2, float f, float f2) {
                byte b = r2;
                mda mdaVar = this.b;
                switch (b) {
                    case 0:
                        mdaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        mdaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        mva mvaVar2 = new mva(z56Var, mva.r);
        mvaVar2.m = cq1.j(0.25f, 750.0f, 1.0f);
        boolean z = true;
        mvaVar2.b(new su3(this) {
            public final mda b;

            {
                this.b = this;
            }

            @Override
            public final void a(mva mvaVar22, float f, float f2) {
                byte b = r2;
                mda mdaVar = this.b;
                switch (b) {
                    case 0:
                        mdaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        mdaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        qu3 qu3Var = mva.v;
        mva mvaVar3 = new mva(z56Var, qu3Var);
        mvaVar3.m = cq1.j(0.0f, 750.0f, 1.0f);
        mva mvaVar4 = new mva(gdaVar, qu3Var);
        mvaVar4.m = cq1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(mvaVar, mvaVar2, mvaVar3, mvaVar4));
        for (mva mvaVar5 : mvaVarArr) {
            if (mvaVar5 != null) {
                arrayList3.add(mvaVar5);
            }
        }
        if (mvaVarArr.length <= 0) {
            z = false;
        }
        this.q = z;
        ((mva) arrayList3.get(0)).a(new fx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            mva mvaVar6 = (mva) obj2;
            arrayList.add(mvaVar6);
            mvaVar6.a(new v21(this, mvaVar6, (byte) 5));
            mvaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
