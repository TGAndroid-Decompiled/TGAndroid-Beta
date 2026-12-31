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
public abstract class pba extends o8 {
    public ArrayList A;
    public boolean B;
    public ju5 C;
    public s2a D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public lba p;
    public TextView q;
    public boolean r;
    public bnc s;
    public khd t;
    public ju5 u;
    public View v;
    public rb9 w;
    public l86 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        ju5 ju5Var = this.C;
        if (ju5Var != null && ju5Var.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new j68(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 19));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, wu1 wu1Var, cg cgVar, View view, int i) {
        s8d b2;
        tuc tucVar = (tuc) list.get(i);
        if (!this.z) {
            if (tucVar.premium_required && !zhf.h(zhf.w0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new ju5((byte) 26, context, this);
                }
                s2a s2aVar = this.D;
                if (s2aVar != null) {
                    pm.r(s2aVar);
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
                    pm.x3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (wu1Var != null) {
                    ju5 ju5Var = this.C;
                    uu1 uu1Var = wu1Var.Na;
                    s2a s2aVar2 = new s2a(this, wu1Var, (byte) 9);
                    ?? o31Var = new o31(context, uu1Var);
                    Drawable drawable = context.getDrawable(2131232325);
                    wf0 wf0Var = o31Var.a;
                    wf0Var.setImageDrawable(drawable);
                    int themedColor = o31Var.getThemedColor(ave.qj);
                    o31Var.c = themedColor;
                    wf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    o31Var.b.setText(pm.X2(rf6.M0(2131745178, null)));
                    a41 a41Var = new a41(uu1Var, context, true);
                    a41Var.e(rf6.M0(2131745177, null));
                    a41Var.b = s2aVar2;
                    o31Var.setButton(a41Var);
                    c41 f = c41.f(ju5Var, o31Var, 1500);
                    f.e.addCallback(new nba(this, f));
                    f.j();
                }
                s2a s2aVar3 = new s2a(this, windowManager, (byte) 10);
                this.D = s2aVar3;
                pm.i3(s2aVar3, 2500L);
                return;
            }
            this.z = true;
            rb9 rb9Var = this.w;
            oba obaVar = (oba) view;
            bnc bncVar = tucVar.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cgVar.b;
            lqb lqbVar = (lqb) cgVar.c;
            gg7 gg7Var = (gg7) cgVar.d;
            float f2 = ChatActivityEnterView.s9;
            if (chatActivityEnterView.u0 == null) {
                return;
            }
            if (lqbVar != null) {
                lqbVar.default_send_as = bncVar;
            }
            chatActivityEnterView.Q2(true);
            vy1 vy1Var = chatActivityEnterView.R3;
            if (vy1Var == null || !vy1Var.s0(nth.n(bncVar))) {
                long j = chatActivityEnterView.I3;
                long n = nth.n(bncVar);
                lqb P0 = gg7Var.P0(-j);
                if (P0 != null) {
                    P0.default_send_as = gg7Var.C1(n);
                    gg7Var.getMessagesStorage().U1(P0, false);
                    gg7Var.getNotificationCenter().k(ws7.F, Long.valueOf(j), P0.default_send_as);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7Var.n1(j);
                tLMethod.send_as = gg7Var.n1(n);
                gg7Var.getConnectionsManager().sendRequest(tLMethod, new ma7(gg7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            apa apaVar = obaVar.a;
            boolean isSelected = apaVar.isSelected();
            apaVar.getLocationInWindow(iArr);
            apaVar.a(true, true);
            apa apaVar2 = new apa(chatActivityEnterView.getContext());
            long j2 = bncVar.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                iqb O0 = gg7Var.O0(Long.valueOf(j2));
                if (O0 != null) {
                    apaVar2.setAvatar(O0);
                }
            } else {
                long j4 = bncVar.user_id;
                if (j4 != 0 && (b2 = gg7Var.b2(Long.valueOf(j4))) != null) {
                    apaVar2.setAvatar(b2);
                }
            }
            for (int i2 = 0; i2 < rb9Var.getChildCount(); i2++) {
                View childAt = rb9Var.getChildAt(i2);
                if ((childAt instanceof oba) && childAt != obaVar) {
                    ((oba) childAt).a.a(false, true);
                }
            }
            wo1 wo1Var = new wo1(chatActivityEnterView, apaVar2, iArr, obaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            pm.i3(wo1Var, j3);
        }
    }

    public final void l(ata... ataVarArr) {
        lba lbaVar = this.p;
        ju5 ju5Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((ata) obj).d();
        }
        arrayList.clear();
        ju5Var.setPivotX(pm.M(8.0f));
        ju5Var.setPivotY(ju5Var.getMeasuredHeight() - pm.M(8.0f));
        lbaVar.setPivotX(0.0f);
        lbaVar.setPivotY(0.0f);
        ju5Var.setScaleX(1.0f);
        ju5Var.setScaleY(1.0f);
        lbaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        ata ataVar = new ata(ju5Var, ata.q);
        ataVar.m = vp1.k(0.25f, 750.0f, 1.0f);
        ataVar.b(new qu3(this) {
            public final pba b;

            {
                this.b = this;
            }

            @Override
            public final void a(ata ataVar2, float f, float f2) {
                byte b = r2;
                pba pbaVar = this.b;
                switch (b) {
                    case 0:
                        pbaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        pbaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        ata ataVar2 = new ata(ju5Var, ata.r);
        ataVar2.m = vp1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        ataVar2.b(new qu3(this) {
            public final pba b;

            {
                this.b = this;
            }

            @Override
            public final void a(ata ataVar22, float f, float f2) {
                byte b = r2;
                pba pbaVar = this.b;
                switch (b) {
                    case 0:
                        pbaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        pbaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        ou3 ou3Var = ata.v;
        ata ataVar3 = new ata(ju5Var, ou3Var);
        ataVar3.m = vp1.k(0.0f, 750.0f, 1.0f);
        ata ataVar4 = new ata(lbaVar, ou3Var);
        ataVar4.m = vp1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(ataVar, ataVar2, ataVar3, ataVar4));
        for (ata ataVar5 : ataVarArr) {
            if (ataVar5 != null) {
                arrayList3.add(ataVar5);
            }
        }
        if (ataVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((ata) arrayList3.get(0)).a(new nx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            ata ataVar6 = (ata) obj2;
            arrayList.add(ataVar6);
            ataVar6.a(new f31(this, ataVar6, (byte) 5));
            ataVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
