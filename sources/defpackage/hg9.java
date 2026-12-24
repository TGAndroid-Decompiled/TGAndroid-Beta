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
public final class hg9 extends LinearLayout {
    public final ArrayList a;
    public final fg9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final ud6 e;

    public hg9(Context context) {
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
        frameLayout.addView(frameLayout2, n6f.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        y19 y19Var = new y19(context, (byte) 2);
        ImageView imageView = new ImageView(y19Var.getContext());
        imageView.setImageResource(2131232070);
        r1c.s(imageView, p0c.y6, null, PorterDuff.Mode.SRC_ATOP);
        y19Var.addView(imageView);
        frameLayout.addView(y19Var, n6f.e(24, 24, 17));
        fg9 fg9Var = new fg9(context);
        this.b = fg9Var;
        fg9Var.setLayerType(2, null);
        frameLayout.addView(fg9Var, n6f.e(70, 70, 17));
        addView(frameLayout, n6f.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131753308, null));
        textView.setTextSize(1, 20.0f);
        r1c.X(textView, p0c.A6, null);
        addView(textView, n6f.t(-2, -2, 1, 0, 15, 0, 7));
        ud6 ud6Var = new ud6(getContext(), null);
        this.e = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(1);
        r1c.X(ud6Var, p0c.d5, null);
        ud6Var.setLineSpacing(ud6Var.getLineSpacingExtra(), ud6Var.getLineSpacingMultiplier() * 1.1f);
        addView(ud6Var, n6f.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        fg9 fg9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(pk7.u1(znc.t0).M0(Long.valueOf(-qi3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        a73 a73Var = a73.f;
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
            fg9 fg9Var2 = (fg9) frameLayout.getChildAt(i5);
            if (fg9Var2.getTag() == null) {
                arrayList6.add(fg9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            fg9 fg9Var3 = new fg9(getContext());
            fg9Var3.setLayerType(2, null);
            fg9Var3.d = chat4;
            ad0 ad0Var = fg9Var3.e;
            ad0Var.p(chat4);
            fg9Var3.a.g(chat4, ad0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(fg9Var3, i, n6f.e(70, 70, 17));
            fg9Var3.setTranslationX(bm.M(23.0f) * (-size5));
            fg9Var3.setAlpha(0.0f);
            fg9Var3.setScaleX(0.1f);
            fg9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            fg9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(a73Var).setDuration(200L).start();
            if (size5 == 0) {
                hw hwVar = fg9Var3.b;
                hwVar.setScaleY(1.0f);
                hwVar.setScaleX(1.0f);
                hwVar.setAlpha(1.0f);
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
                    fg9Var = (fg9) obj6;
                    if (fg9Var.d == chat5) {
                        break;
                    }
                } else {
                    fg9Var = null;
                    break;
                }
            }
            if (fg9Var != null) {
                fg9Var.setTag("REMOVED");
                fg9Var.animate().alpha(0.0f).translationXBy(bm.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(a73Var).setDuration(200L).setListener(new gg9(this, fg9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    fg9 fg9Var4 = (fg9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (fg9Var4 != fg9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        fg9Var4.animate().translationX((-(size9 - i10)) * bm.M(23.0f)).setInterpolator(a73Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (o40.h(i8, arrayList6) == fg9Var && arrayList6.size() > i8) {
                    ((fg9) o40.h(2, arrayList6)).b.setScaleY(0.1f);
                    ((fg9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((fg9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(a73Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        fg9 fg9Var5 = this.b;
        if (fg9Var5.d == null) {
            fg9Var5.d = chat;
            ad0 ad0Var2 = fg9Var5.e;
            ad0Var2.p(chat);
            fg9Var5.a.g(chat, ad0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(a73Var).translationX(bm.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(a73Var).translationX(0.0f).setDuration(200L).start();
        }
        fg9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(a73Var).translationX(0.0f).setDuration(200L).start();
            fg9Var5.animate().setInterpolator(a73Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(a73Var).translationX(-bm.M(48.0f)).setDuration(200L).start();
        fg9Var5.animate().setInterpolator(a73Var).translationX(bm.M(48.0f)).setDuration(200L).start();
    }
}
