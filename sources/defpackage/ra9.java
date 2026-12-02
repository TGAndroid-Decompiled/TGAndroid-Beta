package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ra9 extends LinearLayout {
    public final ArrayList a;
    public final pa9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final na6 e;

    public ra9(Context context) {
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
        frameLayout.addView(frameLayout2, tye.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        sw8 sw8Var = new sw8(context, (byte) 2);
        ImageView imageView = new ImageView(sw8Var.getContext());
        imageView.setImageResource(2131232064);
        vub.s(imageView, xtb.E6, null, PorterDuff.Mode.SRC_ATOP);
        sw8Var.addView(imageView);
        frameLayout.addView(sw8Var, tye.e(24, 24, 17));
        pa9 pa9Var = new pa9(context);
        this.b = pa9Var;
        pa9Var.setLayerType(2, null);
        frameLayout.addView(pa9Var, tye.e(70, 70, 17));
        addView(frameLayout, tye.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setText(pf6.M0(2131753306, null));
        textView.setTextSize(1, 20.0f);
        vub.X(textView, xtb.G6, null);
        addView(textView, tye.t(-2, -2, 1, 0, 15, 0, 7));
        na6 na6Var = new na6(getContext(), null);
        this.e = na6Var;
        na6Var.setTextSize(1, 14.0f);
        na6Var.setGravity(1);
        vub.X(na6Var, xtb.j5, null);
        na6Var.setLineSpacing(na6Var.getLineSpacingExtra(), na6Var.getLineSpacingMultiplier() * 1.1f);
        addView(na6Var, tye.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        pa9 pa9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(zg7.s1(ygc.t0).M0(Long.valueOf(-uh3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        j63 j63Var = j63.f;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (true) {
            arrayList2 = this.a;
            if (i3 >= size2) {
                break;
            }
            Object obj2 = arrayList3.get(i3);
            i3++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
            if (!arrayList2.contains(chat2)) {
                arrayList5.add(chat2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
            if (!arrayList3.contains(chat3)) {
                arrayList4.add(chat3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        while (true) {
            frameLayout = this.d;
            if (i5 >= frameLayout.getChildCount()) {
                break;
            }
            pa9 pa9Var2 = (pa9) frameLayout.getChildAt(i5);
            if (pa9Var2.getTag() == null) {
                arrayList6.add(pa9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            pa9 pa9Var3 = new pa9(getContext());
            pa9Var3.setLayerType(2, null);
            pa9Var3.d = chat4;
            oc0 oc0Var = pa9Var3.e;
            oc0Var.p(chat4);
            pa9Var3.a.g(chat4, oc0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(pa9Var3, i, tye.e(70, 70, 17));
            pa9Var3.setTranslationX(ol.M(23.0f) * (-size5));
            pa9Var3.setAlpha(0.0f);
            pa9Var3.setScaleX(0.1f);
            pa9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            pa9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(j63Var).setDuration(200L).start();
            if (size5 == 0) {
                wv wvVar = pa9Var3.b;
                wvVar.setScaleY(1.0f);
                wvVar.setScaleX(1.0f);
                wvVar.setAlpha(1.0f);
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
            TLRPC.Chat chat5 = (TLRPC.Chat) obj5;
            int size7 = arrayList6.size();
            int i9 = 0;
            while (true) {
                if (i9 < size7) {
                    Object obj6 = arrayList6.get(i9);
                    i9++;
                    pa9Var = (pa9) obj6;
                    if (pa9Var.d == chat5) {
                        break;
                    }
                } else {
                    pa9Var = null;
                    break;
                }
            }
            if (pa9Var != null) {
                pa9Var.setTag("REMOVED");
                pa9Var.animate().alpha(0.0f).translationXBy(ol.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63Var).setDuration(200L).setListener(new qa9(this, pa9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    pa9 pa9Var4 = (pa9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (pa9Var4 != pa9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        pa9Var4.animate().translationX((-(size9 - i10)) * ol.M(23.0f)).setInterpolator(j63Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (z00.g(i8, arrayList6) == pa9Var && arrayList6.size() > i8) {
                    ((pa9) z00.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((pa9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((pa9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(j63Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        pa9 pa9Var5 = this.b;
        if (pa9Var5.d == null) {
            pa9Var5.d = chat;
            oc0 oc0Var2 = pa9Var5.e;
            oc0Var2.p(chat);
            pa9Var5.a.g(chat, oc0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(j63Var).translationX(ol.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(j63Var).translationX(0.0f).setDuration(200L).start();
        }
        pa9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(j63Var).translationX(0.0f).setDuration(200L).start();
            pa9Var5.animate().setInterpolator(j63Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(j63Var).translationX(-ol.M(48.0f)).setDuration(200L).start();
        pa9Var5.animate().setInterpolator(j63Var).translationX(ol.M(48.0f)).setDuration(200L).start();
    }
}
