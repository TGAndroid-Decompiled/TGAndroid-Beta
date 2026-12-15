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
public final class je9 extends LinearLayout {
    public final ArrayList a;
    public final he9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final fd6 e;

    public je9(Context context) {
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
        frameLayout.addView(frameLayout2, h3f.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        j09 j09Var = new j09(context, (byte) 2);
        ImageView imageView = new ImageView(j09Var.getContext());
        imageView.setImageResource(2131232066);
        ezb.s(imageView, cyb.y6, null, PorterDuff.Mode.SRC_ATOP);
        j09Var.addView(imageView);
        frameLayout.addView(j09Var, h3f.e(24, 24, 17));
        he9 he9Var = new he9(context);
        this.b = he9Var;
        he9Var.setLayerType(2, null);
        frameLayout.addView(he9Var, h3f.e(70, 70, 17));
        addView(frameLayout, h3f.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setText(hi6.M0(2131753308, null));
        textView.setTextSize(1, 20.0f);
        ezb.X(textView, cyb.A6, null);
        addView(textView, h3f.t(-2, -2, 1, 0, 15, 0, 7));
        fd6 fd6Var = new fd6(getContext(), null);
        this.e = fd6Var;
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setGravity(1);
        ezb.X(fd6Var, cyb.d5, null);
        fd6Var.setLineSpacing(fd6Var.getLineSpacingExtra(), fd6Var.getLineSpacingMultiplier() * 1.1f);
        addView(fd6Var, h3f.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        he9 he9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(lj7.s1(dlc.t0).M0(Long.valueOf(-si3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        f73 f73Var = f73.f;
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
            he9 he9Var2 = (he9) frameLayout.getChildAt(i5);
            if (he9Var2.getTag() == null) {
                arrayList6.add(he9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            he9 he9Var3 = new he9(getContext());
            he9Var3.setLayerType(2, null);
            he9Var3.d = chat4;
            ad0 ad0Var = he9Var3.e;
            ad0Var.p(chat4);
            he9Var3.a.g(chat4, ad0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(he9Var3, i, h3f.e(70, 70, 17));
            he9Var3.setTranslationX(bm.M(23.0f) * (-size5));
            he9Var3.setAlpha(0.0f);
            he9Var3.setScaleX(0.1f);
            he9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            he9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(f73Var).setDuration(200L).start();
            if (size5 == 0) {
                hw hwVar = he9Var3.b;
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
                    he9Var = (he9) obj6;
                    if (he9Var.d == chat5) {
                        break;
                    }
                } else {
                    he9Var = null;
                    break;
                }
            }
            if (he9Var != null) {
                he9Var.setTag("REMOVED");
                he9Var.animate().alpha(0.0f).translationXBy(bm.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(f73Var).setDuration(200L).setListener(new ie9(this, he9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    he9 he9Var4 = (he9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (he9Var4 != he9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        he9Var4.animate().translationX((-(size9 - i10)) * bm.M(23.0f)).setInterpolator(f73Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (o40.h(i8, arrayList6) == he9Var && arrayList6.size() > i8) {
                    ((he9) o40.h(2, arrayList6)).b.setScaleY(0.1f);
                    ((he9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((he9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(f73Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        he9 he9Var5 = this.b;
        if (he9Var5.d == null) {
            he9Var5.d = chat;
            ad0 ad0Var2 = he9Var5.e;
            ad0Var2.p(chat);
            he9Var5.a.g(chat, ad0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(f73Var).translationX(bm.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(f73Var).translationX(0.0f).setDuration(200L).start();
        }
        he9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(f73Var).translationX(0.0f).setDuration(200L).start();
            he9Var5.animate().setInterpolator(f73Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(f73Var).translationX(-bm.M(48.0f)).setDuration(200L).start();
        he9Var5.animate().setInterpolator(f73Var).translationX(bm.M(48.0f)).setDuration(200L).start();
    }
}
