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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class dga extends m8 {
    public ArrayList A;
    public boolean B;
    public sx5 C;
    public mda D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public zfa p;
    public TextView q;
    public boolean r;
    public cic s;
    public o6d t;
    public sx5 u;
    public View v;
    public kf9 w;
    public tb6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        sx5 sx5Var = this.C;
        if (sx5Var != null && sx5Var.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new e98(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 19));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, yv1 yv1Var, ag agVar, View view, int i) {
        qzc b2;
        snc sncVar = (snc) list.get(i);
        if (!this.z) {
            if (sncVar.premium_required && !b6f.h(b6f.w0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new sx5((byte) 25, context, this);
                }
                mda mdaVar = this.D;
                if (mdaVar != null) {
                    nm.r(mdaVar);
                }
                if (this.C.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    nm.x3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (yv1Var != null) {
                    sx5 sx5Var = this.C;
                    wv1 wv1Var = yv1Var.Na;
                    mda mdaVar2 = new mda(this, yv1Var, (byte) 4);
                    ?? z31Var = new z31(context, wv1Var);
                    Drawable drawable = context.getDrawable(2131232325);
                    cg0 cg0Var = z31Var.a;
                    cg0Var.setImageDrawable(drawable);
                    int themedColor = z31Var.getThemedColor(aje.qj);
                    z31Var.c = themedColor;
                    cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    z31Var.b.setText(nm.X2(ki6.M0(2131745211, null)));
                    l41 l41Var = new l41(wv1Var, context, true);
                    l41Var.e(ki6.M0(2131745210, null));
                    l41Var.b = mdaVar2;
                    z31Var.setButton(l41Var);
                    n41 f = n41.f(sx5Var, z31Var, 1500);
                    f.e.addCallback(new bga(this, f));
                    f.j();
                }
                mda mdaVar3 = new mda(this, windowManager, (byte) 5);
                this.D = mdaVar3;
                nm.i3(mdaVar3, 2500L);
                return;
            }
            this.z = true;
            kf9 kf9Var = this.w;
            cga cgaVar = (cga) view;
            cic cicVar = sncVar.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) agVar.b;
            vub vubVar = (vub) agVar.c;
            gj7 gj7Var = (gj7) agVar.d;
            float f2 = ChatActivityEnterView.s9;
            if (chatActivityEnterView.u0 == null) {
                return;
            }
            if (vubVar != null) {
                vubVar.default_send_as = cicVar;
            }
            chatActivityEnterView.O2(true);
            yz1 yz1Var = chatActivityEnterView.R3;
            if (yz1Var == null || !yz1Var.l0(fj3.n(cicVar))) {
                long j = chatActivityEnterView.I3;
                long n = fj3.n(cicVar);
                vub P0 = gj7Var.P0(-j);
                if (P0 != null) {
                    P0.default_send_as = gj7Var.C1(n);
                    gj7Var.getMessagesStorage().T1(P0, false);
                    gj7Var.getNotificationCenter().k(yv7.F, Long.valueOf(j), P0.default_send_as);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7Var.n1(j);
                tLMethod.send_as = gj7Var.n1(n);
                gj7Var.getConnectionsManager().sendRequest(tLMethod, new jd7(gj7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            xta xtaVar = cgaVar.a;
            boolean isSelected = xtaVar.isSelected();
            xtaVar.getLocationInWindow(iArr);
            xtaVar.a(true, true);
            xta xtaVar2 = new xta(chatActivityEnterView.getContext());
            long j2 = cicVar.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                tub O0 = gj7Var.O0(Long.valueOf(j2));
                if (O0 != null) {
                    xtaVar2.setAvatar(O0);
                }
            } else {
                long j4 = cicVar.user_id;
                if (j4 != 0 && (b2 = gj7Var.b2(Long.valueOf(j4))) != null) {
                    xtaVar2.setAvatar(b2);
                }
            }
            for (int i2 = 0; i2 < kf9Var.getChildCount(); i2++) {
                View childAt = kf9Var.getChildAt(i2);
                if ((childAt instanceof cga) && childAt != cgaVar) {
                    ((cga) childAt).a.a(false, true);
                }
            }
            mp1 mp1Var = new mp1(chatActivityEnterView, xtaVar2, iArr, cgaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            nm.i3(mp1Var, j3);
        }
    }

    public final void l(xxa... xxaVarArr) {
        zfa zfaVar = this.p;
        sx5 sx5Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((xxa) obj).d();
        }
        arrayList.clear();
        sx5Var.setPivotX(nm.M(8.0f));
        sx5Var.setPivotY(sx5Var.getMeasuredHeight() - nm.M(8.0f));
        zfaVar.setPivotX(0.0f);
        zfaVar.setPivotY(0.0f);
        sx5Var.setScaleX(1.0f);
        sx5Var.setScaleY(1.0f);
        zfaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        xxa xxaVar = new xxa(sx5Var, xxa.q);
        xxaVar.m = mq1.k(0.25f, 750.0f, 1.0f);
        xxaVar.b(new fw3(this) {
            public final dga b;

            {
                this.b = this;
            }

            @Override
            public final void a(xxa xxaVar2, float f, float f2) {
                byte b = r2;
                dga dgaVar = this.b;
                switch (b) {
                    case 0:
                        dgaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        dgaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        xxa xxaVar2 = new xxa(sx5Var, xxa.r);
        xxaVar2.m = mq1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        xxaVar2.b(new fw3(this) {
            public final dga b;

            {
                this.b = this;
            }

            @Override
            public final void a(xxa xxaVar22, float f, float f2) {
                byte b = r2;
                dga dgaVar = this.b;
                switch (b) {
                    case 0:
                        dgaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        dgaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        dw3 dw3Var = xxa.v;
        xxa xxaVar3 = new xxa(sx5Var, dw3Var);
        xxaVar3.m = mq1.k(0.0f, 750.0f, 1.0f);
        xxa xxaVar4 = new xxa(zfaVar, dw3Var);
        xxaVar4.m = mq1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(xxaVar, xxaVar2, xxaVar3, xxaVar4));
        for (xxa xxaVar5 : xxaVarArr) {
            if (xxaVar5 != null) {
                arrayList3.add(xxaVar5);
            }
        }
        if (xxaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((xxa) arrayList3.get(0)).a(new yx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            xxa xxaVar6 = (xxa) obj2;
            arrayList.add(xxaVar6);
            xxaVar6.a(new q31(this, xxaVar6, (byte) 5));
            xxaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
