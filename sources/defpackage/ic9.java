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
public final class ic9 extends LinearLayout {
    public final ArrayList a;
    public final gc9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final db6 e;

    public ic9(Context context) {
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
        frameLayout.addView(frameLayout2, n0f.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        gy8 gy8Var = new gy8(context, (byte) 2);
        ImageView imageView = new ImageView(gy8Var.getContext());
        imageView.setImageResource(2131232064);
        qwb.s(imageView, svb.E6, null, PorterDuff.Mode.SRC_ATOP);
        gy8Var.addView(imageView);
        frameLayout.addView(gy8Var, n0f.e(24, 24, 17));
        gc9 gc9Var = new gc9(context);
        this.b = gc9Var;
        gc9Var.setLayerType(2, null);
        frameLayout.addView(gc9Var, n0f.e(70, 70, 17));
        addView(frameLayout, n0f.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131753307, null));
        textView.setTextSize(1, 20.0f);
        qwb.X(textView, svb.G6, null);
        addView(textView, n0f.t(-2, -2, 1, 0, 15, 0, 7));
        db6 db6Var = new db6(getContext(), null);
        this.e = db6Var;
        db6Var.setTextSize(1, 14.0f);
        db6Var.setGravity(1);
        qwb.X(db6Var, svb.j5, null);
        db6Var.setLineSpacing(db6Var.getLineSpacingExtra(), db6Var.getLineSpacingMultiplier() * 1.1f);
        addView(db6Var, n0f.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        gc9 gc9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(qh7.s1(uic.t0).M0(Long.valueOf(-ai3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        n63 n63Var = n63.f;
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
            gc9 gc9Var2 = (gc9) frameLayout.getChildAt(i5);
            if (gc9Var2.getTag() == null) {
                arrayList6.add(gc9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            gc9 gc9Var3 = new gc9(getContext());
            gc9Var3.setLayerType(2, null);
            gc9Var3.d = chat4;
            uc0 uc0Var = gc9Var3.e;
            uc0Var.p(chat4);
            gc9Var3.a.g(chat4, uc0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(gc9Var3, i, n0f.e(70, 70, 17));
            gc9Var3.setTranslationX(ul.M(23.0f) * (-size5));
            gc9Var3.setAlpha(0.0f);
            gc9Var3.setScaleX(0.1f);
            gc9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            gc9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(n63Var).setDuration(200L).start();
            if (size5 == 0) {
                cw cwVar = gc9Var3.b;
                cwVar.setScaleY(1.0f);
                cwVar.setScaleX(1.0f);
                cwVar.setAlpha(1.0f);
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
                    gc9Var = (gc9) obj6;
                    if (gc9Var.d == chat5) {
                        break;
                    }
                } else {
                    gc9Var = null;
                    break;
                }
            }
            if (gc9Var != null) {
                gc9Var.setTag("REMOVED");
                gc9Var.animate().alpha(0.0f).translationXBy(ul.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(n63Var).setDuration(200L).setListener(new hc9(this, gc9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    gc9 gc9Var4 = (gc9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (gc9Var4 != gc9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        gc9Var4.animate().translationX((-(size9 - i10)) * ul.M(23.0f)).setInterpolator(n63Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (f10.g(i8, arrayList6) == gc9Var && arrayList6.size() > i8) {
                    ((gc9) f10.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((gc9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((gc9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(n63Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        gc9 gc9Var5 = this.b;
        if (gc9Var5.d == null) {
            gc9Var5.d = chat;
            uc0 uc0Var2 = gc9Var5.e;
            uc0Var2.p(chat);
            gc9Var5.a.g(chat, uc0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(n63Var).translationX(ul.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(n63Var).translationX(0.0f).setDuration(200L).start();
        }
        gc9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(n63Var).translationX(0.0f).setDuration(200L).start();
            gc9Var5.animate().setInterpolator(n63Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(n63Var).translationX(-ul.M(48.0f)).setDuration(200L).start();
        gc9Var5.animate().setInterpolator(n63Var).translationX(ul.M(48.0f)).setDuration(200L).start();
    }
}
