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
public abstract class nda extends m8 {
    public boolean A;
    public kda B;
    public kca C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public hda o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public a66 t;
    public View u;
    public mc9 v;
    public v86 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override
    public void dismiss() {
        if (this.A) {
            return;
        }
        kda kdaVar = this.B;
        if (kdaVar != null && kdaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new aj8(this, (WindowManager) this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, bw1 bw1Var, pe peVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.y) {
            if (tL_sendAsPeer.premium_required && !ygc.h(ygc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.B == null) {
                    this.B = new kda(this, context);
                }
                kca kcaVar = this.C;
                if (kcaVar != null) {
                    ol.r(kcaVar);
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
                    kda kdaVar = this.B;
                    zv1 zv1Var = bw1Var.Da;
                    kca kcaVar2 = new kca(this, bw1Var, (byte) 3);
                    ?? f31Var = new f31(context, zv1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    af0 af0Var = f31Var.a;
                    af0Var.setImageDrawable(drawable);
                    int themedColor = f31Var.getThemedColor(xtb.yj);
                    f31Var.c = themedColor;
                    af0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    f31Var.b.setText(ol.T2(pf6.M0(2131745370, null)));
                    r31 r31Var = new r31(zv1Var, context, true);
                    r31Var.e(pf6.M0(2131745369, null));
                    r31Var.b = kcaVar2;
                    f31Var.setButton(r31Var);
                    t31 f = t31.f(kdaVar, f31Var, 1500);
                    f.e.addCallback(new lda(this, f));
                    f.j();
                }
                kca kcaVar3 = new kca(this, windowManager, (byte) 4);
                this.C = kcaVar3;
                ol.e3(kcaVar3, 2500L);
                return;
            }
            this.y = true;
            mc9 mc9Var = this.v;
            mda mdaVar = (mda) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) peVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) peVar.c;
            zg7 zg7Var = (zg7) peVar.d;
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
                TLRPC.ChatFull N0 = zg7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = zg7Var.y1(n);
                    zg7Var.getMessagesStorage().P1(N0, false);
                    zg7Var.getNotificationCenter().k(es7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = zg7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = zg7Var.j1(n);
                zg7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new hb7(zg7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            mra mraVar = mdaVar.a;
            boolean isSelected = mraVar.isSelected();
            mraVar.getLocationInWindow(iArr);
            mraVar.a(true, true);
            mra mraVar2 = new mra(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = zg7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    mraVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = zg7Var.X1(Long.valueOf(j4))) != null) {
                    mraVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < mc9Var.getChildCount(); i3++) {
                View childAt = mc9Var.getChildAt(i3);
                if ((childAt instanceof mda) && childAt != mdaVar) {
                    ((mda) childAt).a.a(false, true);
                }
            }
            cp1 cp1Var = new cp1(chatActivityEnterView, mraVar2, iArr, mdaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            ol.e3(cp1Var, j3);
        }
    }

    public final void l(nva... nvaVarArr) {
        hda hdaVar = this.o;
        a66 a66Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((nva) obj).d();
        }
        arrayList.clear();
        a66Var.setPivotX(ol.M(8.0f));
        a66Var.setPivotY(a66Var.getMeasuredHeight() - ol.M(8.0f));
        hdaVar.setPivotX(0.0f);
        hdaVar.setPivotY(0.0f);
        a66Var.setScaleX(1.0f);
        a66Var.setScaleY(1.0f);
        hdaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        nva nvaVar = new nva(a66Var, nva.q);
        nvaVar.m = cq1.j(0.25f, 750.0f, 1.0f);
        nvaVar.b(new su3(this) {
            public final nda b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar2, float f, float f2) {
                byte b = r2;
                nda ndaVar = this.b;
                switch (b) {
                    case 0:
                        ndaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ndaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        nva nvaVar2 = new nva(a66Var, nva.r);
        nvaVar2.m = cq1.j(0.25f, 750.0f, 1.0f);
        boolean z = true;
        nvaVar2.b(new su3(this) {
            public final nda b;

            {
                this.b = this;
            }

            @Override
            public final void a(nva nvaVar22, float f, float f2) {
                byte b = r2;
                nda ndaVar = this.b;
                switch (b) {
                    case 0:
                        ndaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ndaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        qu3 qu3Var = nva.v;
        nva nvaVar3 = new nva(a66Var, qu3Var);
        nvaVar3.m = cq1.j(0.0f, 750.0f, 1.0f);
        nva nvaVar4 = new nva(hdaVar, qu3Var);
        nvaVar4.m = cq1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(nvaVar, nvaVar2, nvaVar3, nvaVar4));
        for (nva nvaVar5 : nvaVarArr) {
            if (nvaVar5 != null) {
                arrayList3.add(nvaVar5);
            }
        }
        if (nvaVarArr.length <= 0) {
            z = false;
        }
        this.q = z;
        ((nva) arrayList3.get(0)).a(new fx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            nva nvaVar6 = (nva) obj2;
            arrayList.add(nvaVar6);
            nvaVar6.a(new v21(this, nvaVar6, (byte) 5));
            nvaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
