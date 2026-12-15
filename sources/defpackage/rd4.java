package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
public final class rd4 extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(sd4 sd4Var) {
        boolean z;
        char c;
        gic M = gic.M(rd4.class);
        M.H = sd4Var;
        StringBuilder sb = new StringBuilder(sd4Var.b);
        sb.append('|');
        sb.append(sd4Var.d);
        sb.append('|');
        sb.append((CharSequence) sd4Var.c);
        sb.append("|null|");
        sb.append(sd4Var.g);
        sb.append('|');
        boolean z2 = false;
        if (sd4Var.h != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ArrayList arrayList = sd4Var.i;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qd4 qd4Var = (qd4) obj;
            sb.append('|');
            sb.append(qd4Var.a);
            if (sd4Var.j.contains(qd4Var.a)) {
                c = '+';
            } else {
                c = '-';
            }
            sb.append(c);
        }
        ArrayList arrayList2 = sd4Var.l;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append('|');
            sb.append((CharSequence) ((od4) obj2).a);
            sb.append(true);
        }
        sb.append('|');
        if (sd4Var.m != null) {
            z2 = true;
        }
        sb.append(z2);
        M.I = sb.toString();
        return M;
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        boolean z2;
        boolean z3;
        boolean z4;
        Boolean bool;
        ud4 ud4Var = (ud4) view;
        sd4 sd4Var = (sd4) gicVar.H;
        View view2 = ud4.P;
        sd4 sd4Var2 = ud4Var.L;
        if (sd4Var2 != null && sd4Var2.a.equals(sd4Var.a)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !TextUtils.equals(ud4Var.M, sd4Var.b)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z2 || (sd4Var.m == null && (ud4Var.G < 1.0f || ud4Var.J != null))) {
            ValueAnimator valueAnimator = ud4Var.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                ud4Var.J.cancel();
                ud4Var.J = null;
            }
            if (ud4Var.G < 1.0f) {
                ud4Var.G = 1.0f;
                for (int i = 0; i < ud4Var.getChildCount(); i++) {
                    ud4Var.getChildAt(i).setAlpha(1.0f);
                }
                ud4Var.requestLayout();
            }
            ValueAnimator valueAnimator2 = ud4Var.K;
            if (valueAnimator2 != null) {
                valueAnimator2.end();
            }
            for (int i2 = 0; i2 < ud4Var.getChildCount(); i2++) {
                ud4Var.getChildAt(i2).setAlpha(1.0f);
                ud4Var.getChildAt(i2).setTranslationY(0.0f);
            }
        }
        ud4Var.L = sd4Var;
        if (z3) {
            ud4Var.M = sd4Var.b;
            vy3 vy3Var = new vy3(ud4Var, (byte) 15);
            if (ud4Var.isAttachedToWindow() && ud4Var.getHeight() != 0) {
                ValueAnimator valueAnimator3 = ud4Var.K;
                if (valueAnimator3 != null) {
                    valueAnimator3.removeAllListeners();
                    ud4Var.K.cancel();
                }
                int height = ud4Var.getHeight();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ud4Var.K = ofFloat;
                ofFloat.addUpdateListener(new md4(ud4Var, (byte) 0));
                ofFloat.addListener(new nd4(ud4Var, height, vy3Var, (byte) 0));
                ofFloat.setDuration(130L);
                ofFloat.setInterpolator(f73.g);
                ofFloat.start();
            } else {
                ValueAnimator valueAnimator4 = ud4Var.K;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                vy3Var.run();
            }
        } else if (z2 && ud4Var.M != null) {
            TextView textView = ud4Var.c;
            ArrayList arrayList = ud4Var.e;
            ArrayList arrayList2 = sd4Var.i;
            ArrayList arrayList3 = sd4Var.l;
            int size = arrayList2.size();
            ArrayList arrayList4 = ud4Var.d;
            if (size == arrayList4.size() && arrayList3.size() == arrayList.size()) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i3 = 0;
            while (true) {
                if (z4) {
                    if (i3 < arrayList4.size()) {
                        if (TextUtils.equals((String) ((pd4) arrayList4.get(i3)).getTag(), ((qd4) arrayList2.get(i3)).a) && TextUtils.equals(((pd4) arrayList4.get(i3)).getText().toString(), ((qd4) arrayList2.get(i3)).b.toString())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i3++;
                    } else {
                        if (!TextUtils.equals(textView.getText(), sd4Var.c)) {
                            String str = sd4Var.c;
                            textView.animate().cancel();
                            textView.animate().alpha(0.0f).setDuration(125L).withEndAction(new z24(ud4Var, str, (byte) 13)).start();
                        }
                        View view3 = ud4Var.h;
                        if ((view3 instanceof fd4) && (bool = sd4Var.f) != null) {
                            fd4 fd4Var = (fd4) view3;
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue != fd4Var.a) {
                                long uptimeMillis = SystemClock.uptimeMillis();
                                if (fd4Var.isAttachedToWindow()) {
                                    fd4Var.b = fd4Var.a;
                                    fd4Var.c = fd4Var.s;
                                    fd4Var.d = uptimeMillis;
                                } else {
                                    fd4Var.d = -1L;
                                }
                                fd4Var.a = booleanValue;
                                fd4Var.s = uptimeMillis;
                                fd4Var.invalidate();
                            }
                        }
                        ud4Var.setSubtitle(null);
                        ud4Var.setClose(sd4Var.h);
                        for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                            ((pd4) arrayList4.get(i4)).a(sd4Var.j.contains(((qd4) arrayList2.get(i4)).a), true);
                        }
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            td4 td4Var = (td4) arrayList.get(i5);
                            od4 od4Var = (od4) arrayList3.get(i5);
                            if (!TextUtils.equals(td4Var.getText(), od4Var.a)) {
                                td4Var.setText(od4Var.a);
                            }
                            td4Var.setEnabled(true);
                        }
                    }
                } else {
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList4.get(i6);
                        i6++;
                        pd4 pd4Var = (pd4) obj;
                        if (pd4Var.getTag() instanceof String) {
                            hashSet.add((String) pd4Var.getTag());
                        }
                    }
                    int height2 = ud4Var.getHeight();
                    ud4Var.a(sd4Var);
                    if (ud4Var.isAttachedToWindow() && height2 > 0 && ud4Var.J == null) {
                        int size3 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj2 = arrayList4.get(i7);
                            i7++;
                            pd4 pd4Var2 = (pd4) obj2;
                            if (!hashSet.contains(pd4Var2.getTag())) {
                                pd4Var2.setAlpha(0.0f);
                            }
                        }
                        ValueAnimator valueAnimator5 = ud4Var.K;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                        }
                        ud4Var.H = height2;
                        ud4Var.I = 0.0f;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        ud4Var.K = ofFloat2;
                        ofFloat2.addUpdateListener(new fl(ud4Var, hashSet, (byte) 16));
                        ofFloat2.addListener(new zi2(ud4Var, (byte) 25));
                        ofFloat2.setDuration(320L);
                        ofFloat2.setInterpolator(f73.h);
                        ofFloat2.start();
                    }
                }
            }
        } else {
            ud4Var.M = sd4Var.b;
            ud4Var.a(sd4Var);
        }
        Runnable runnable = sd4Var.m;
        if (runnable != null && ud4Var.J == null) {
            if (ud4Var.isAttachedToWindow() && ud4Var.getHeight() != 0) {
                z24 z24Var = new z24(new boolean[1], runnable, (byte) 14);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ud4Var.J = ofFloat3;
                ofFloat3.addUpdateListener(new fl(ud4Var, z24Var, (byte) 17));
                ud4Var.J.addListener(new zi2(z24Var, (byte) 23));
                ud4Var.J.setDuration(380L);
                ud4Var.J.setInterpolator(f73.h);
                ud4Var.J.start();
                return;
            }
            runnable.run();
        }
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        return TextUtils.equals((String) gicVar.I, (String) gicVar2.I);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new ud4(i, yxbVar, context);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        return ((sd4) gicVar.H).a.equals(((sd4) gicVar2.H).a);
    }

    @Override
    public final boolean f() {
        return false;
    }
}
