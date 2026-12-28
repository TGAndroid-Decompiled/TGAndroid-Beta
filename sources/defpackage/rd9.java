package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class rd9 extends LinearLayout {
    public final ArrayList a;
    public final qd9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final kd6 e;

    public rd9(Context context) {
        super(context);
        this.a = new ArrayList();
        setOrientation(1);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, nqh.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        am8 am8Var = new am8(context, (byte) 7);
        ImageView imageView = new ImageView(am8Var.getContext());
        imageView.setImageResource(2131232071);
        cke.s(imageView, aje.y6, null, PorterDuff.Mode.SRC_ATOP);
        am8Var.addView(imageView);
        frameLayout.addView(am8Var, nqh.e(24, 24, 17));
        qd9 qd9Var = new qd9(context);
        this.b = qd9Var;
        qd9Var.setLayerType(2, null);
        frameLayout.addView(qd9Var, nqh.e(70, 70, 17));
        addView(frameLayout, nqh.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131753276, null));
        textView.setTextSize(1, 20.0f);
        cke.X(textView, aje.A6, null);
        addView(textView, nqh.t(-2, -2, 1, 0, 15, 0, 7));
        kd6 kd6Var = new kd6(getContext(), null);
        this.e = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(1);
        cke.X(kd6Var, aje.d5, null);
        kd6Var.setLineSpacing(kd6Var.getLineSpacingExtra(), kd6Var.getLineSpacingMultiplier() * 1.1f);
        addView(kd6Var, nqh.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(tub tubVar, ArrayList arrayList) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        qd9 qd9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(gj7.w1(b6f.w0).O0(Long.valueOf(-fj3.n(((ngc) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        h63 h63Var = h63.f;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (true) {
            arrayList2 = this.a;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i3);
            i3++;
            tub tubVar2 = (tub) obj2;
            if (!arrayList2.contains(tubVar2)) {
                arrayList5.add(tubVar2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            tub tubVar3 = (tub) obj3;
            if (!arrayList3.contains(tubVar3)) {
                arrayList4.add(tubVar3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        while (true) {
            frameLayout = this.d;
            if (i5 >= frameLayout.getChildCount()) {
                break;
            }
            qd9 qd9Var2 = (qd9) frameLayout.getChildAt(i5);
            if (qd9Var2.getTag() == null) {
                arrayList6.add(qd9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            tub tubVar4 = (tub) obj4;
            qd9 qd9Var3 = new qd9(getContext());
            qd9Var3.setLayerType(2, null);
            qd9Var3.d = tubVar4;
            sd0 sd0Var = qd9Var3.e;
            sd0Var.o(tubVar4);
            qd9Var3.a.g(tubVar4, sd0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(qd9Var3, i, nqh.e(70, 70, 17));
            qd9Var3.setTranslationX(nm.M(23.0f) * (-size5));
            qd9Var3.setAlpha(0.0f);
            qd9Var3.setScaleX(0.1f);
            qd9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            qd9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(h63Var).setDuration(200L).start();
            if (size5 == 0) {
                tw twVar = qd9Var3.b;
                twVar.setScaleY(1.0f);
                twVar.setScaleX(1.0f);
                twVar.setAlpha(1.0f);
            }
            arrayList5 = arrayList7;
            i = 0;
        }
        ArrayList arrayList8 = arrayList5;
        int size6 = arrayList4.size();
        int i7 = 0;
        while (true) {
            int i8 = 1;
            if (i7 >= size6) {
                break;
            }
            Object obj5 = arrayList4.get(i7);
            i7++;
            tub tubVar5 = (tub) obj5;
            int size7 = arrayList6.size();
            int i9 = 0;
            while (true) {
                if (i9 < size7) {
                    Object obj6 = arrayList6.get(i9);
                    i9++;
                    qd9Var = (qd9) obj6;
                    if (qd9Var.d == tubVar5) {
                        break;
                    }
                } else {
                    qd9Var = null;
                    break;
                }
            }
            if (qd9Var != null) {
                qd9Var.setTag("REMOVED");
                qd9Var.animate().alpha(0.0f).translationXBy(nm.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(h63Var).setDuration(200L).setListener(new e98((Object) this, (Object) qd9Var, (byte) 8)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    qd9 qd9Var4 = (qd9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (qd9Var4 != qd9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        qd9Var4.animate().translationX((-(size9 - i10)) * nm.M(23.0f)).setInterpolator(h63Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (h50.g(i8, arrayList6) == qd9Var && arrayList6.size() > i8) {
                    ((qd9) h50.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((qd9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((qd9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(h63Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        qd9 qd9Var5 = this.b;
        if (qd9Var5.d == null) {
            qd9Var5.d = tubVar;
            sd0 sd0Var2 = qd9Var5.e;
            sd0Var2.o(tubVar);
            qd9Var5.a.g(tubVar, sd0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(h63Var).translationX(nm.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(h63Var).translationX(0.0f).setDuration(200L).start();
        }
        qd9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(h63Var).translationX(0.0f).setDuration(200L).start();
            qd9Var5.animate().setInterpolator(h63Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(h63Var).translationX(-nm.M(48.0f)).setDuration(200L).start();
        qd9Var5.animate().setInterpolator(h63Var).translationX(nm.M(48.0f)).setDuration(200L).start();
    }
}
