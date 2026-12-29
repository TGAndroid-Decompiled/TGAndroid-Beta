package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
public final class jf9 extends LinearLayout {
    public final ArrayList a;
    public final if9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final od6 e;

    public jf9(Context context) {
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
        frameLayout.addView(frameLayout2, euh.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        sn8 sn8Var = new sn8(context, (byte) 7);
        ImageView imageView = new ImageView(sn8Var.getContext());
        imageView.setImageResource(2131232071);
        ane.s(imageView, yle.y6, null, PorterDuff.Mode.SRC_ATOP);
        sn8Var.addView(imageView);
        frameLayout.addView(sn8Var, euh.e(24, 24, 17));
        if9 if9Var = new if9(context);
        this.b = if9Var;
        if9Var.setLayerType(2, null);
        frameLayout.addView(if9Var, euh.e(70, 70, 17));
        addView(frameLayout, euh.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131753276, null));
        textView.setTextSize(1, 20.0f);
        ane.X(textView, yle.A6, null);
        addView(textView, euh.t(-2, -2, 1, 0, 15, 0, 7));
        od6 od6Var = new od6(getContext(), null);
        this.e = od6Var;
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(1);
        ane.X(od6Var, yle.d5, null);
        od6Var.setLineSpacing(od6Var.getLineSpacingExtra(), od6Var.getLineSpacingMultiplier() * 1.1f);
        addView(od6Var, euh.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(bxb bxbVar, ArrayList arrayList) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        if9 if9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(mk7.w1(t9f.w0).O0(Long.valueOf(-gj3.n(((fjc) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        i63 i63Var = i63.f;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (true) {
            arrayList2 = this.a;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i3);
            i3++;
            bxb bxbVar2 = (bxb) obj2;
            if (!arrayList2.contains(bxbVar2)) {
                arrayList5.add(bxbVar2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            bxb bxbVar3 = (bxb) obj3;
            if (!arrayList3.contains(bxbVar3)) {
                arrayList4.add(bxbVar3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        while (true) {
            frameLayout = this.d;
            if (i5 >= frameLayout.getChildCount()) {
                break;
            }
            if9 if9Var2 = (if9) frameLayout.getChildAt(i5);
            if (if9Var2.getTag() == null) {
                arrayList6.add(if9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            bxb bxbVar4 = (bxb) obj4;
            if9 if9Var3 = new if9(getContext());
            if9Var3.setLayerType(2, null);
            if9Var3.d = bxbVar4;
            sd0 sd0Var = if9Var3.e;
            sd0Var.o(bxbVar4);
            if9Var3.a.g(bxbVar4, sd0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(if9Var3, i, euh.e(70, 70, 17));
            if9Var3.setTranslationX(nm.M(23.0f) * (-size5));
            if9Var3.setAlpha(0.0f);
            if9Var3.setScaleX(0.1f);
            if9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            if9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(i63Var).setDuration(200L).start();
            if (size5 == 0) {
                tw twVar = if9Var3.b;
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
            bxb bxbVar5 = (bxb) obj5;
            int size7 = arrayList6.size();
            int i9 = 0;
            while (true) {
                if (i9 < size7) {
                    Object obj6 = arrayList6.get(i9);
                    i9++;
                    if9Var = (if9) obj6;
                    if (if9Var.d == bxbVar5) {
                        break;
                    }
                } else {
                    if9Var = null;
                    break;
                }
            }
            if (if9Var != null) {
                if9Var.setTag("REMOVED");
                if9Var.animate().alpha(0.0f).translationXBy(nm.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(i63Var).setDuration(200L).setListener(new wa8((Object) this, (Object) if9Var, (byte) 8)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    if9 if9Var4 = (if9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (if9Var4 != if9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        if9Var4.animate().translationX((-(size9 - i10)) * nm.M(23.0f)).setInterpolator(i63Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (h50.g(i8, arrayList6) == if9Var && arrayList6.size() > i8) {
                    ((if9) h50.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((if9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((if9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(i63Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        if9 if9Var5 = this.b;
        if (if9Var5.d == null) {
            if9Var5.d = bxbVar;
            sd0 sd0Var2 = if9Var5.e;
            sd0Var2.o(bxbVar);
            if9Var5.a.g(bxbVar, sd0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(i63Var).translationX(nm.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(i63Var).translationX(0.0f).setDuration(200L).start();
        }
        if9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(i63Var).translationX(0.0f).setDuration(200L).start();
            if9Var5.animate().setInterpolator(i63Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(i63Var).translationX(-nm.M(48.0f)).setDuration(200L).start();
        if9Var5.animate().setInterpolator(i63Var).translationX(nm.M(48.0f)).setDuration(200L).start();
    }
}
