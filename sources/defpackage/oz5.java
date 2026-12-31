package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class oz5 extends sy0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public nz5 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ya2 n1;
    public pv o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public bnc v1;
    public bnc w1;
    public h4c x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, bnc bncVar, nz5 nz5Var) {
        int i2;
        ju5 ju5Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                p13 p13Var = new p13(eVar, arrayList, j, nz5Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(p13Var);
                    return;
                } else {
                    p13Var.show();
                    return;
                }
            }
            return;
        }
        ?? sy0Var = new sy0(context, false);
        sy0Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        sy0Var.r1 = arrayList2;
        sy0Var.A1 = nz5Var;
        sy0Var.u1 = i;
        Drawable e = c50.e(context, 2131232760);
        sy0Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    bnc bncVar2 = (bnc) sy0Var.r1.get(i6);
                    if (z77.G1(bncVar2) == selfId) {
                        sy0Var.w1 = bncVar2;
                        sy0Var.v1 = bncVar2;
                        break;
                    }
                    i6++;
                }
            } else if (bncVar != null) {
                long G1 = z77.G1(bncVar);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    bnc bncVar3 = (bnc) sy0Var.r1.get(i7);
                    if (z77.G1(bncVar3) == G1) {
                        sy0Var.w1 = bncVar3;
                        sy0Var.v1 = bncVar3;
                        break;
                    }
                    i7++;
                }
            } else {
                sy0Var.v1 = (bnc) arrayList2.get(0);
            }
            Drawable drawable = sy0Var.k1;
            i2 = ave.v0(null, ave.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = ave.v0(null, ave.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            sy0Var.l1 = true;
            sy0Var.m1 = v0;
            sy0Var.v1 = (bnc) arrayList2.get(0);
            i2 = v0;
        }
        sy0Var.E(i2);
        if (sy0Var.u1 == 0) {
            ?? dkVar = new dk((oz5) sy0Var, context);
            dkVar.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(dkVar);
            sy0Var.Q = nestedScrollView;
            ju5Var = dkVar;
        } else {
            ju5 ju5Var2 = new ju5((byte) 2, context, sy0Var);
            sy0Var.b = ju5Var2;
            ju5Var2.setWillNotDraw(false);
            ViewGroup viewGroup = sy0Var.b;
            int i8 = sy0Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            ju5Var = ju5Var2;
        }
        iqb O0 = gg7.w1(sy0Var.a).O0(Long.valueOf(-j));
        pv pvVar = new pv((byte) 26, context, (Object) sy0Var);
        sy0Var.o1 = pvVar;
        sy0Var.getContext();
        if (sy0Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        pvVar.setLayoutManager(new l86(i3, false));
        pvVar.setAdapter(new st((byte) 12, context, (Object) sy0Var));
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.setClipToPadding(false);
        pvVar.setEnabled(true);
        pvVar.setSelectorDrawableColor(0);
        bwe.l(pvVar, 21, ave.u5, null);
        pvVar.setOnScrollListener(new qo2(sy0Var, (byte) 26));
        pvVar.setOnItemClickListener(new k0(sy0Var, O0, (byte) 14));
        if (i != 0) {
            ju5Var.addView(pvVar, g2i.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            pvVar.setSelectorDrawableColor(0);
            pvVar.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624340, 120, 120, null);
            imageView.d();
            ju5Var.addView(imageView, g2i.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        sy0Var.p1 = textView;
        qp8.w(textView, 1, 20.0f);
        if (i == 2) {
            bwe.X(textView, ave.Wg, null);
        } else {
            bwe.X(textView, ave.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (gd2.W(O0)) {
                textView.setText(rf6.M0(2131744321, null));
            } else {
                textView.setText(rf6.M0(2131744318, null));
            }
            ju5Var.addView(textView, g2i.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(rf6.M0(2131742794, null));
            } else if (gd2.W(O0)) {
                textView.setText(rf6.M0(2131742884, null));
            } else {
                textView.setText(rf6.M0(2131742776, null));
            }
            ju5Var.addView(textView, g2i.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(sy0Var.getContext());
        sy0Var.q1 = textView2;
        if (i == 2) {
            bwe.X(textView2, ave.Xg, null);
        } else {
            bwe.X(textView2, ave.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = sy0Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long G12 = z77.G1((bnc) sy0Var.r1.get(i9));
            if (G12 < 0) {
                iqb O02 = gg7.w1(sy0Var.a).O0(Long.valueOf(-G12));
                if (!gd2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        sy0Var.q1.setMovementMethod(new lm((byte) 0));
        bwe.G(sy0Var.q1, ave.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (gd2.T(O0) && !O0.megagroup) {
                sb.append(rf6.M0(2131742866, null));
            } else {
                sb.append(rf6.M0(2131742741, null));
            }
            if (sy0Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(rf6.M0(2131742851, null));
            } else {
                sy0Var.o1.setVisibility(8);
            }
            sy0Var.q1.setText(sb);
            sy0Var.q1.setGravity(49);
            ju5Var.addView(sy0Var.q1, g2i.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = sy0Var.q1;
            if (z) {
                textView3.setText(rf6.M0(2131742739, null));
            } else {
                textView3.setText(rf6.M0(2131742740, null));
            }
            TextView textView4 = sy0Var.q1;
            if (rf6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            ju5Var.addView(sy0Var.q1, g2i.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            pv pvVar2 = sy0Var.o1;
            if (sy0Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            ju5Var.addView(pvVar2, g2i.t(i5, 95, 49, 0, 6, 0, 0));
        }
        ya2 ya2Var = new ya2((oz5) sy0Var, context, false);
        sy0Var.n1 = ya2Var;
        ((View) ya2Var.d).setOnClickListener(new kx5(sy0Var, nz5Var, (byte) 2));
        if (sy0Var.u1 == 0) {
            ju5Var.addView(ya2Var, g2i.t(-1, 50, 51, 0, 0, 0, 0));
            ya2 ya2Var2 = new ya2((oz5) sy0Var, context, true);
            if (gd2.W(O0)) {
                ya2Var2.a(rf6.M0(2131742870, null), false);
            } else {
                ya2Var2.a(rf6.M0(2131742749, null), false);
            }
            ((View) ya2Var2.d).setOnClickListener(new c15(sy0Var, (byte) 18));
            ju5Var.addView(ya2Var2, g2i.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            ju5Var.addView(ya2Var, g2i.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        sy0Var.B0(false, O0);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(sy0Var);
                return;
            }
            return;
        }
        sy0Var.show();
    }

    public static void y0(Activity activity, long j, l5 l5Var, ni7 ni7Var) {
        int i = E1;
        int i2 = l5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            ni7Var.s(z);
            return;
        }
        bf bfVar = new bf(3, null, activity);
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i2).n1(j);
        bfVar.setOnCancelListener(new mz5(l5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new lu0(bfVar, j, l5Var, ni7Var)), (byte) 1));
        try {
            bfVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, l5 l5Var, e eVar, int i, bnc bncVar, nz5 nz5Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = l5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    nz5Var.a(gg7.w1(i3).n1(z77.G1((bnc) B1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, B1, eVar, i, bncVar, nz5Var);
                    return;
                }
            }
            bf bfVar = new bf(3, null, context);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = gg7.w1(i3).n1(j);
            bfVar.setOnCancelListener(new mz5(l5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new j65(bfVar, l5Var, nz5Var, j, context, eVar, i, bncVar)), (byte) 0));
            try {
                bfVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(boolean z, iqb iqbVar) {
        String str;
        ya2 ya2Var = this.n1;
        if (this.u1 == 0) {
            if (gd2.W(iqbVar)) {
                ya2Var.a(rf6.a0("VoipChannelStartVoiceChat", null, 2131742863, new Object[0]), z);
                return;
            } else {
                ya2Var.a(rf6.a0("VoipGroupStartVoiceChat", null, 2131742732, new Object[0]), z);
                return;
            }
        }
        long G1 = z77.G1(this.v1);
        boolean D = nth.D(G1);
        int i = this.a;
        if (D) {
            ya2Var.a(rf6.a0("VoipGroupContinueAs", null, 2131742799, iif.k(gg7.w1(i).b2(Long.valueOf(G1)), true)), z);
            return;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-G1));
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        ya2Var.a(rf6.a0("VoipGroupContinueAs", null, 2131742799, str), z);
    }

    @Override
    public final void C() {
        super.C();
        h4c h4cVar = this.x1;
        if (h4cVar != null) {
            nz5 nz5Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            nz5Var.a(h4cVar, z, this.y1, false);
        }
    }

    public final void C0() {
        pv pvVar = this.o1;
        if (this.u1 != 0) {
            if (pvVar.getChildCount() <= 0) {
                int paddingTop = pvVar.getPaddingTop();
                this.t1 = paddingTop;
                pvVar.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = pvVar.getChildAt(0);
            bb9 bb9Var = (bb9) pvVar.J(childAt);
            int top = childAt.getTop() - pm.M(9.0f);
            if (top > 0 && bb9Var != null && bb9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(pm.M(19.0f) + top);
                this.q1.setTranslationY(pm.M(56.0f) + top);
                this.t1 = i;
                pvVar.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = ave.v0(null, ave.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
