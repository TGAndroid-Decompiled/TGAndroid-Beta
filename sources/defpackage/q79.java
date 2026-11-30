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
public final class q79 extends LinearLayout {
    public final ArrayList a;
    public final o79 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final s76 e;

    public q79(Context context) {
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
        frameLayout.addView(frameLayout2, que.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        ot8 ot8Var = new ot8(context, (byte) 2);
        ImageView imageView = new ImageView(ot8Var.getContext());
        imageView.setImageResource(2131232064);
        nrb.s(imageView, pqb.E6, null, PorterDuff.Mode.SRC_ATOP);
        ot8Var.addView(imageView);
        frameLayout.addView(ot8Var, que.e(24, 24, 17));
        o79 o79Var = new o79(context);
        this.b = o79Var;
        o79Var.setLayerType(2, null);
        frameLayout.addView(o79Var, que.e(70, 70, 17));
        addView(frameLayout, que.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131753306, null));
        textView.setTextSize(1, 20.0f);
        nrb.X(textView, pqb.G6, null);
        addView(textView, que.t(-2, -2, 1, 0, 15, 0, 7));
        s76 s76Var = new s76(getContext(), null);
        this.e = s76Var;
        s76Var.setTextSize(1, 14.0f);
        s76Var.setGravity(1);
        nrb.X(s76Var, pqb.j5, null);
        s76Var.setLineSpacing(s76Var.getLineSpacingExtra(), s76Var.getLineSpacingMultiplier() * 1.1f);
        addView(s76Var, que.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        o79 o79Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(ce7.s1(pdc.t0).M0(Long.valueOf(-fg3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        t43 t43Var = t43.f;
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
            o79 o79Var2 = (o79) frameLayout.getChildAt(i5);
            if (o79Var2.getTag() == null) {
                arrayList6.add(o79Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            o79 o79Var3 = new o79(getContext());
            o79Var3.setLayerType(2, null);
            o79Var3.d = chat4;
            rb0 rb0Var = o79Var3.e;
            rb0Var.p(chat4);
            o79Var3.a.g(chat4, rb0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(o79Var3, i, que.e(70, 70, 17));
            o79Var3.setTranslationX(gl.M(23.0f) * (-size5));
            o79Var3.setAlpha(0.0f);
            o79Var3.setScaleX(0.1f);
            o79Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            o79Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(t43Var).setDuration(200L).start();
            if (size5 == 0) {
                kv kvVar = o79Var3.b;
                kvVar.setScaleY(1.0f);
                kvVar.setScaleX(1.0f);
                kvVar.setAlpha(1.0f);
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
                    o79Var = (o79) obj6;
                    if (o79Var.d == chat5) {
                        break;
                    }
                } else {
                    o79Var = null;
                    break;
                }
            }
            if (o79Var != null) {
                o79Var.setTag("REMOVED");
                o79Var.animate().alpha(0.0f).translationXBy(gl.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(t43Var).setDuration(200L).setListener(new p79(this, o79Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    o79 o79Var4 = (o79) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (o79Var4 != o79Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        o79Var4.animate().translationX((-(size9 - i10)) * gl.M(23.0f)).setInterpolator(t43Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (b00.g(i8, arrayList6) == o79Var && arrayList6.size() > i8) {
                    ((o79) b00.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((o79) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((o79) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(t43Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        o79 o79Var5 = this.b;
        if (o79Var5.d == null) {
            o79Var5.d = chat;
            rb0 rb0Var2 = o79Var5.e;
            rb0Var2.p(chat);
            o79Var5.a.g(chat, rb0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(t43Var).translationX(gl.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(t43Var).translationX(0.0f).setDuration(200L).start();
        }
        o79Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(t43Var).translationX(0.0f).setDuration(200L).start();
            o79Var5.animate().setInterpolator(t43Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(t43Var).translationX(-gl.M(48.0f)).setDuration(200L).start();
        o79Var5.animate().setInterpolator(t43Var).translationX(gl.M(48.0f)).setDuration(200L).start();
    }
}
