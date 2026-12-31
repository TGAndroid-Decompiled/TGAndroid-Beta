package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class jc4 extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(kc4 kc4Var) {
        boolean z;
        char c;
        aff M = aff.M(jc4.class);
        M.H = kc4Var;
        StringBuilder sb = new StringBuilder(kc4Var.b);
        sb.append('|');
        sb.append(kc4Var.d);
        sb.append('|');
        sb.append((CharSequence) kc4Var.c);
        sb.append("|null|");
        sb.append(kc4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (kc4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = kc4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ic4 ic4Var = (ic4) obj;
            sb.append('|');
            sb.append(ic4Var.a);
            if (kc4Var.j.contains(ic4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = kc4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((gc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (kc4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        mc4 mc4Var = (mc4) view;
        kc4 kc4Var = (kc4) affVar.H;
        View view2 = mc4.S;
        kc4 kc4Var2 = mc4Var.O;
        int i = 0;
        if (kc4Var2 != null && kc4Var2.a.equals(kc4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(mc4Var.P, kc4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (kc4Var.m == null && (mc4Var.J < 1.0f || mc4Var.M != null))) {
            ValueAnimator valueAnimator = mc4Var.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                mc4Var.M.cancel();
                mc4Var.M = null;
            }
            if (mc4Var.J < 1.0f) {
                mc4Var.J = 1.0f;
                for (int i2 = 0; i2 < mc4Var.getChildCount(); i2++) {
                    mc4Var.getChildAt(i2).setAlpha(1.0f);
                }
                mc4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = mc4Var.N;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < mc4Var.getChildCount(); i3++) {
                mc4Var.getChildAt(i3).setAlpha(1.0f);
                mc4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        mc4Var.O = kc4Var;
        if (z3) {
            mc4Var.P = kc4Var.b;
            xx3 xx3Var = new xx3(mc4Var, (byte) 17);
            if (mc4Var.isAttachedToWindow() && mc4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = mc4Var.N;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    mc4Var.N.cancel();
                }
                int height = mc4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                mc4Var.N = ofFloat;
                ofFloat.addUpdateListener(new nb4(mc4Var, (byte) 2));
                ofFloat.addListener(new fc4(mc4Var, height, xx3Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(t43.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = mc4Var.N;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                xx3Var.run();
            }
        } else if (z2 && mc4Var.P != null) {
            TextView textView = mc4Var.c;
            ArrayList arrayList = mc4Var.e;
            ArrayList arrayList2 = kc4Var.i;
            ArrayList arrayList3 = kc4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = mc4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((hc4) arrayList4.get(i4)).getTag(), ((ic4) arrayList2.get(i4)).a) && TextUtils.equals(((hc4) arrayList4.get(i4)).getText().toString(), ((ic4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), kc4Var.c)) {
                            String str = kc4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new ly3(mc4Var, str, (byte) 17)).start();
                        }
                        View view3 = mc4Var.h;
                        if ((view3 instanceof yb4) && (bool = kc4Var.f) != null) {
                            yb4 yb4Var = (yb4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != yb4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (yb4Var.isAttachedToWindow()) {
                                    yb4Var.b = yb4Var.a;
                                    yb4Var.c = yb4Var.s;
                                    yb4Var.d = uptimeMillis;
                                } else {
                                    yb4Var.d = -1L;
                                }
                                yb4Var.a = booleanValue;
                                yb4Var.s = uptimeMillis;
                                yb4Var.invalidate();
                            }
                        }
                        mc4Var.setSubtitle(null);
                        mc4Var.setClose(kc4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((hc4) arrayList4.get(i5)).a(kc4Var.j.contains(((ic4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            lc4 lc4Var = (lc4) arrayList.get(i);
                            gc4 gc4Var = (gc4) arrayList3.get(i);
                            if (!TextUtils.equals(lc4Var.getText(), gc4Var.a)) {
                                lc4Var.setText(gc4Var.a);
                            }
                            lc4Var.setEnabled(true);
                            i++;
                        }
                    }
                } else {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList4.get(i6);
                        i6++;
                        hc4 hc4Var = (hc4) obj;
                        if (hc4Var.getTag() instanceof String) {
                            hashSet.add((String) hc4Var.getTag());
                        }
                    }
                    int height2 = mc4Var.getHeight();
                    mc4Var.a(kc4Var);
                    if (mc4Var.isAttachedToWindow() && height2 > 0 && mc4Var.M == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            hc4 hc4Var2 = (hc4) obj2;
                            if (!hashSet.contains(hc4Var2.getTag())) {
                                hc4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = mc4Var.N;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        mc4Var.K = height2;
                        mc4Var.L = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        mc4Var.N = ofFloat2;
                        ofFloat2.addUpdateListener(new tl(mc4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new qf2(mc4Var, (byte) 29));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(t43.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            mc4Var.P = kc4Var.b;
            mc4Var.a(kc4Var);
        }
        Runnable runnable = kc4Var.m;
        if (runnable != null && mc4Var.M == null) {
            if (mc4Var.isAttachedToWindow() && mc4Var.getHeight() != 0) {
                ly3 ly3Var = new ly3(new boolean[1], runnable, (byte) 18);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                mc4Var.M = ofFloat3;
                ofFloat3.addUpdateListener(new tl(mc4Var, ly3Var, (byte) 17));
                mc4Var.M.addListener(new qf2(ly3Var, (byte) 27));
                mc4Var.M.setDuration(380L);
                mc4Var.M.setInterpolator(t43.h);
                mc4Var.M.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        return TextUtils.equals((String) affVar.I, (String) affVar2.I);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new mc4(i, wueVar, context);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        return ((kc4) affVar.H).a.equals(((kc4) affVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
