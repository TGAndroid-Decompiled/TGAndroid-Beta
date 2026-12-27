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
public final class vm9 extends LinearLayout {
    public final ArrayList a;
    public final tm9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final pj6 e;

    public vm9(Context context) {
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
        frameLayout.addView(frameLayout2, tzg.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        k79 k79Var = new k79(context, (byte) 3);
        ImageView imageView = new ImageView(k79Var.getContext());
        imageView.setImageResource(2131232071);
        qsd.s(imageView, ord.y6, null, PorterDuff.Mode.SRC_ATOP);
        k79Var.addView(imageView);
        frameLayout.addView(k79Var, tzg.e(24, 24, 17));
        tm9 tm9Var = new tm9(context);
        this.b = tm9Var;
        tm9Var.setLayerType(2, null);
        frameLayout.addView(tm9Var, tzg.e(70, 70, 17));
        addView(frameLayout, tzg.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131753276, null));
        textView.setTextSize(1, 20.0f);
        qsd.X(textView, ord.A6, null);
        addView(textView, tzg.t(-2, -2, 1, 0, 15, 0, 7));
        pj6 pj6Var = new pj6(getContext(), null);
        this.e = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(1);
        qsd.X(pj6Var, ord.d5, null);
        pj6Var.setLineSpacing(pj6Var.getLineSpacingExtra(), pj6Var.getLineSpacingMultiplier() * 1.1f);
        addView(pj6Var, tzg.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        tm9 tm9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(kq7.w1(mfe.w0).O0(Long.valueOf(-dm3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        d93 d93Var = d93.f;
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
            tm9 tm9Var2 = (tm9) frameLayout.getChildAt(i5);
            if (tm9Var2.getTag() == null) {
                arrayList6.add(tm9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            tm9 tm9Var3 = new tm9(getContext());
            tm9Var3.setLayerType(2, null);
            tm9Var3.d = chat4;
            je0 je0Var = tm9Var3.e;
            je0Var.p(chat4);
            tm9Var3.a.g(chat4, je0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(tm9Var3, i, tzg.e(70, 70, 17));
            tm9Var3.setTranslationX(an.M(23.0f) * (-size5));
            tm9Var3.setAlpha(0.0f);
            tm9Var3.setScaleX(0.1f);
            tm9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            tm9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(d93Var).setDuration(200L).start();
            if (size5 == 0) {
                hx hxVar = tm9Var3.b;
                hxVar.setScaleY(1.0f);
                hxVar.setScaleX(1.0f);
                hxVar.setAlpha(1.0f);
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
                    tm9Var = (tm9) obj6;
                    if (tm9Var.d == chat5) {
                        break;
                    }
                } else {
                    tm9Var = null;
                    break;
                }
            }
            if (tm9Var != null) {
                tm9Var.setTag("REMOVED");
                tm9Var.animate().alpha(0.0f).translationXBy(an.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(d93Var).setDuration(200L).setListener(new um9(this, tm9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    tm9 tm9Var4 = (tm9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (tm9Var4 != tm9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        tm9Var4.animate().translationX((-(size9 - i10)) * an.M(23.0f)).setInterpolator(d93Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (w50.g(i8, arrayList6) == tm9Var && arrayList6.size() > i8) {
                    ((tm9) w50.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((tm9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((tm9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(d93Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        tm9 tm9Var5 = this.b;
        if (tm9Var5.d == null) {
            tm9Var5.d = chat;
            je0 je0Var2 = tm9Var5.e;
            je0Var2.p(chat);
            tm9Var5.a.g(chat, je0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(d93Var).translationX(an.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(d93Var).translationX(0.0f).setDuration(200L).start();
        }
        tm9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(d93Var).translationX(0.0f).setDuration(200L).start();
            tm9Var5.animate().setInterpolator(d93Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(d93Var).translationX(-an.M(48.0f)).setDuration(200L).start();
        tm9Var5.animate().setInterpolator(d93Var).translationX(an.M(48.0f)).setDuration(200L).start();
    }
}
