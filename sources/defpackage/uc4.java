package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class uc4 extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(vc4 vc4Var) {
        boolean z;
        char c;
        rfc L = rfc.L(uc4.class);
        L.H = vc4Var;
        StringBuilder sb = new StringBuilder(vc4Var.b);
        sb.append('|');
        sb.append(vc4Var.d);
        sb.append('|');
        sb.append((CharSequence) vc4Var.c);
        sb.append("|null|");
        sb.append(vc4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (vc4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = vc4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tc4 tc4Var = (tc4) obj;
            sb.append('|');
            sb.append(tc4Var.a);
            if (vc4Var.j.contains(tc4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = vc4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((rc4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (vc4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        L.I = sb.toString();
        return L;
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        xc4 xc4Var = (xc4) view;
        vc4 vc4Var = (vc4) rfcVar.H;
        View view2 = xc4.P;
        vc4 vc4Var2 = xc4Var.L;
        int i = 0;
        if (vc4Var2 != null && vc4Var2.a.equals(vc4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(xc4Var.M, vc4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (vc4Var.m == null && (xc4Var.G < 1.0f || xc4Var.J != null))) {
            ValueAnimator valueAnimator = xc4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                xc4Var.J.cancel();
                xc4Var.J = null;
            }
            if (xc4Var.G < 1.0f) {
                xc4Var.G = 1.0f;
                for (int i2 = 0; i2 < xc4Var.getChildCount(); i2++) {
                    xc4Var.getChildAt(i2).setAlpha(1.0f);
                }
                xc4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = xc4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i3 = 0; i3 < xc4Var.getChildCount(); i3++) {
                xc4Var.getChildAt(i3).setAlpha(1.0f);
                xc4Var.getChildAt(i3).setTranslationY(0.0f);
            }
        }
        xc4Var.L = vc4Var;
        if (z3) {
            xc4Var.M = vc4Var.b;
            zx3 zx3Var = new zx3(xc4Var, (byte) 15);
            if (xc4Var.isAttachedToWindow() && xc4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = xc4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    xc4Var.K.cancel();
                }
                int height = xc4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                xc4Var.K = ofFloat;
                ofFloat.addUpdateListener(new zb4(xc4Var, (byte) 1));
                ofFloat.addListener(new qc4(xc4Var, height, zx3Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(j63.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = xc4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                zx3Var.run();
            }
        } else if (z2 && xc4Var.M != null) {
            TextView textView = xc4Var.c;
            ArrayList arrayList = xc4Var.e;
            ArrayList arrayList2 = vc4Var.i;
            ArrayList arrayList3 = vc4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = xc4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i4 = 0;
            while (true) {
                if (z4) {
                    if (i4 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((sc4) arrayList4.get(i4)).getTag(), ((tc4) arrayList2.get(i4)).a) && TextUtils.equals(((sc4) arrayList4.get(i4)).getText().toString(), ((tc4) arrayList2.get(i4)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i4++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), vc4Var.c)) {
                            String str = vc4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new d24(xc4Var, str, (byte) 14)).start();
                        }
                        View view3 = xc4Var.h;
                        if ((view3 instanceof jc4) && (bool = vc4Var.f) != null) {
                            jc4 jc4Var = (jc4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != jc4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (jc4Var.isAttachedToWindow()) {
                                    jc4Var.b = jc4Var.a;
                                    jc4Var.c = jc4Var.s;
                                    jc4Var.d = uptimeMillis;
                                } else {
                                    jc4Var.d = -1L;
                                }
                                jc4Var.a = booleanValue;
                                jc4Var.s = uptimeMillis;
                                jc4Var.invalidate();
                            }
                        }
                        xc4Var.setSubtitle(null);
                        xc4Var.setClose(vc4Var.h);
                        for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                            ((sc4) arrayList4.get(i5)).a(vc4Var.j.contains(((tc4) arrayList2.get(i5)).a), true);
                        }
                        while (i < arrayList.size()) {
                            wc4 wc4Var = (wc4) arrayList.get(i);
                            rc4 rc4Var = (rc4) arrayList3.get(i);
                            if (!TextUtils.equals(wc4Var.getText(), rc4Var.a)) {
                                wc4Var.setText(rc4Var.a);
                            }
                            wc4Var.setEnabled(true);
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
                        sc4 sc4Var = (sc4) obj;
                        if (sc4Var.getTag() instanceof String) {
                            hashSet.add((String) sc4Var.getTag());
                        }
                    }
                    int height2 = xc4Var.getHeight();
                    xc4Var.a(vc4Var);
                    if (xc4Var.isAttachedToWindow() && height2 > 0 && xc4Var.J == null) {
                        int size3 = arrayList4.size();
                        while (i < size3) {
                            Object obj2 = arrayList4.get(i);
                            i++;
                            sc4 sc4Var2 = (sc4) obj2;
                            if (!hashSet.contains(sc4Var2.getTag())) {
                                sc4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = xc4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        xc4Var.H = height2;
                        xc4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xc4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new tk(xc4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new ei2(xc4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(j63.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            xc4Var.M = vc4Var.b;
            xc4Var.a(vc4Var);
        }
        Runnable runnable = vc4Var.m;
        if (runnable != null && xc4Var.J == null) {
            if (xc4Var.isAttachedToWindow() && xc4Var.getHeight() != 0) {
                d24 d24Var = new d24(new boolean[1], runnable, (byte) 15);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                xc4Var.J = ofFloat3;
                ofFloat3.addUpdateListener(new tk(xc4Var, d24Var, (byte) 17));
                xc4Var.J.addListener(new ei2(d24Var, (byte) 23));
                xc4Var.J.setDuration(380L);
                xc4Var.J.setInterpolator(j63.h);
                xc4Var.J.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return TextUtils.equals((String) rfcVar.I, (String) rfcVar2.I);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new xc4(i, hvbVar, context);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return ((vc4) rfcVar.H).a.equals(((vc4) rfcVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
