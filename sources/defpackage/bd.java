package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_agent;
public final class bd extends LinearLayout {
    public final ad a;
    public final oo9 b;
    public final zc c;
    public final View d;
    public final View e;
    public final LinearLayout f;
    public final ip h;
    public final wc n;
    public int r;
    public ed s;
    public final fd w;

    public bd(fd fdVar, Context context) {
        super(context);
        int i;
        int i2;
        boolean o;
        int i3;
        int i4;
        int i5;
        this.w = fdVar;
        this.r = -1;
        setOrientation(1);
        int i6 = ord.y8;
        krd krdVar = fdVar.d;
        int u0 = ord.u0(i6, krdVar);
        int q1 = ord.q1(0.5f, u0);
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView l = kl4.l(context, 2131232769);
        l.setScaleType(ImageView.ScaleType.CENTER);
        l.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        frameLayout.addView(l, tzg.d(24, 24.0f, i | 16, 14.0f, 0.0f, 14.0f, 0.0f));
        ad adVar = new ad(context, (byte) 0);
        this.a = adVar;
        adVar.setTextSize(1, 16.0f);
        adVar.setTextColor(u0);
        adVar.setHintTextColor(q1);
        adVar.setCursorColor(ord.u0(ord.xi, krdVar));
        adVar.setCursorSize(an.M(18.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setBackground(null);
        adVar.setPadding(0, 0, 0, 0);
        adVar.setSingleLine();
        adVar.setInputType(524289);
        adVar.setImeOptions(268435459);
        adVar.setHint(qo6.M0(2131754272, null));
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        adVar.setGravity(i2 | 16);
        adVar.setOnEditorActionListener(new t6(this, (byte) 1));
        adVar.addTextChangedListener(new d7(this, (byte) 1));
        frameLayout.addView(adVar, tzg.d(-1, -1.0f, 119, 52.0f, 0.0f, 16.0f, 0.0f));
        addView(frameLayout, tzg.o(-1, 48));
        View view = new View(context);
        this.d = view;
        view.setBackgroundColor(ord.q1(0.1f, u0));
        addView(view, new LinearLayout.LayoutParams(-1, Math.max(1, an.M(0.5f))));
        oo9 oo9Var = new oo9(context, krdVar);
        this.b = oo9Var;
        oo9Var.setLayoutManager(new xh6());
        zc zcVar = new zc(fdVar, (byte) 0);
        this.c = zcVar;
        oo9Var.setAdapter(zcVar);
        oo9Var.setVerticalScrollBarEnabled(false);
        oo9Var.setOverScrollMode(2);
        oo9Var.setItemAnimator(null);
        oo9Var.setClipToPadding(false);
        oo9Var.setPadding(0, an.M(2.0f), 0, an.M(2.0f));
        oo9Var.setSelectorDrawableColor(ord.q1(0.06f, u0));
        oo9Var.setOnItemClickListener(new t(this, (byte) 3));
        oo9Var.l(new x(this, (byte) 2));
        addView(oo9Var, tzg.o(-1, 0));
        View view2 = new View(context);
        this.e = view2;
        if (krdVar != null) {
            o = krdVar.a();
        } else {
            o = ord.I.o();
        }
        if (o) {
            i3 = 1023410176;
        } else {
            i3 = 251658240;
        }
        view2.setBackgroundColor(i3);
        addView(view2, tzg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 8));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(14.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(u0);
        textView.setText(qo6.M0(2131754280, null));
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout2.addView(textView, tzg.e(-2, -2, i4 | 16));
        ip ipVar = new ip(context, false, true, true);
        this.h = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        ipVar.setTextColor(u0);
        if (qo6.a0) {
            i5 = 3;
        } else {
            i5 = 5;
        }
        ipVar.setGravity(i5);
        ipVar.b(0.6f, 240L, d93.h);
        frameLayout2.addView(ipVar, tzg.e(120, 20, (qo6.a0 ? 3 : 5) | 16));
        linearLayout.addView(frameLayout2, tzg.o(-1, 20));
        wc wcVar = new wc(context, krdVar);
        this.n = wcVar;
        wcVar.setListener(new l0(this, (byte) 9));
        linearLayout.addView(wcVar, tzg.k(-14.0f, -4.0f, -14.0f, -14.0f, -1, 56));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        addView(linearLayout, tzg.o(-1, 84));
    }

    public final void a() {
        xh6 xh6Var;
        fd fdVar = this.w;
        if (!fdVar.N && !fdVar.M && (xh6Var = (xh6) this.b.getLayoutManager()) != null && xh6Var.M0() >= this.c.b() - 4) {
            fdVar.o(false);
        }
    }

    public final void b(int i, boolean z) {
        boolean z2;
        String M0;
        int i2 = this.r;
        if (i2 == i) {
            return;
        }
        boolean z3 = false;
        if (i > i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r = i;
        String str = qc.i[i];
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1289163222:
                if (str.equals("expert")) {
                    c = 0;
                    break;
                }
                break;
            case 3135580:
                if (str.equals("fast")) {
                    c = 1;
                    break;
                }
                break;
            case 111384492:
                if (str.equals("ultra")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                M0 = qo6.M0(2131754279, null);
                break;
            case 1:
                M0 = qo6.M0(2131754278, null);
                break;
            case 2:
                M0 = qo6.M0(2131754275, null);
                break;
            default:
                M0 = qo6.M0(2131754277, null);
                break;
        }
        if (z && isAttachedToWindow()) {
            z3 = true;
        }
        this.h.c(M0, z3, !z2);
    }

    public final void c() {
        boolean z;
        fd fdVar = this.w;
        ArrayList arrayList = fdVar.T;
        ArrayList arrayList2 = fdVar.V;
        arrayList2.clear();
        if (TextUtils.isEmpty(fdVar.K) && !arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList2.add(new cd(3, null, qo6.M0(2131754269, null)));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                bic bicVar = (bic) obj;
                bic e = fd.e(bicVar.id, fdVar.Q);
                if (e != null) {
                    bicVar = e;
                }
                arrayList2.add(new cd(0, bicVar, null));
            }
            arrayList2.add(new cd(3, null, qo6.M0(2131754271, null)));
        }
        ArrayList arrayList3 = fdVar.J;
        int size2 = arrayList3.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            bic bicVar2 = (bic) obj2;
            if (!z || fd.e(bicVar2.id, arrayList) == null) {
                arrayList2.add(new cd(0, bicVar2, null));
                i2++;
            }
        }
        if (!fdVar.N && fdVar.M) {
            if (i2 == 0 && !z) {
                arrayList2.add(new cd(2, null, null));
            }
        } else {
            arrayList2.add(new cd(1, null, null));
        }
        this.c.f();
        requestLayout();
    }

    public final void d(boolean z) {
        int i;
        float f;
        fd fdVar = this.w;
        TL_agent.settings settingsVar = fdVar.y.d;
        boolean z2 = false;
        if (settingsVar != null && settingsVar.effort_supported) {
            i = 0;
        } else {
            i = 8;
        }
        LinearLayout linearLayout = this.f;
        if (linearLayout.getVisibility() != i) {
            this.e.setVisibility(i);
            linearLayout.setVisibility(i);
            requestLayout();
        }
        String b = fdVar.y.b();
        int i2 = 0;
        while (true) {
            if (i2 < 4) {
                if (TextUtils.equals(qc.i[i2], b)) {
                    break;
                }
                i2++;
            } else {
                i2 = 1;
                break;
            }
        }
        b(i2, z);
        wc wcVar = this.n;
        if (!wcVar.H && !wcVar.I) {
            ValueAnimator valueAnimator = wcVar.s;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                float f2 = i2;
                if (Math.abs(wcVar.e - f2) >= 0.001f) {
                    if (z) {
                        wcVar.a(i2);
                        return;
                    }
                    wcVar.e = f2;
                    if (f2 > wcVar.b - 1.5f) {
                        z2 = true;
                    }
                    wcVar.r = z2;
                    if (z2) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    wcVar.n = f;
                    wcVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size;
        float f;
        float f2;
        int M;
        float f3 = 48.0f;
        int max = Math.max(1, an.M(0.5f)) + an.M(48.0f);
        fd fdVar = this.w;
        TL_agent.settings settingsVar = fdVar.y.d;
        if (settingsVar != null && settingsVar.effort_supported) {
            max += an.M(96.0f);
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            size = Integer.MAX_VALUE;
        } else {
            size = View.MeasureSpec.getSize(i2);
        }
        int M2 = an.M(4.0f);
        ArrayList arrayList = fdVar.V;
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                cd cdVar = (cd) obj;
                bic bicVar = cdVar.b;
                if (bicVar != null) {
                    int size3 = View.MeasureSpec.getSize(i);
                    ed edVar = this.s;
                    if (edVar == null) {
                        f2 = f3;
                        edVar = new ed(fdVar, getContext());
                        this.s = edVar;
                    } else {
                        f2 = f3;
                    }
                    String str = fdVar.P;
                    if (str == null) {
                        TL_agent.settings settingsVar2 = fdVar.y.d;
                        if (settingsVar2 != null) {
                            str = settingsVar2.model;
                        } else {
                            str = null;
                        }
                    }
                    f = 55.0f;
                    edVar.a(bicVar, TextUtils.equals(bicVar.id, str));
                    this.s.measure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), 0);
                    M = this.s.getMeasuredHeight();
                } else {
                    f2 = f3;
                    f = 55.0f;
                    byte b = cdVar.a;
                    if (b != 2) {
                        if (b != 3) {
                            M = an.M(55.0f);
                        } else {
                            M = an.M(26.0f);
                        }
                    } else {
                        M = an.M(f2);
                    }
                }
                M2 += M;
                if (M2 > an.M(305.0f)) {
                    break;
                }
                f3 = f2;
            } else {
                f = 55.0f;
                break;
            }
        }
        if (!fdVar.M || fdVar.N) {
            M2 = an.M(305.0f);
        }
        int max2 = Math.max(an.M(f), Math.min(Math.min(M2, an.M(305.0f)), size - max));
        this.b.getLayoutParams().height = max2;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(max + max2, 1073741824));
    }
}
