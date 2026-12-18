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
public final class hl9 extends LinearLayout {
    public final ArrayList a;
    public final fl9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final mi6 e;

    public hl9(Context context) {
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
        frameLayout.addView(frameLayout2, zdf.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        d79 d79Var = new d79(context, (byte) 2);
        ImageView imageView = new ImageView(d79Var.getContext());
        imageView.setImageResource(2131232070);
        m7c.s(imageView, j6c.y6, null, PorterDuff.Mode.SRC_ATOP);
        d79Var.addView(imageView);
        frameLayout.addView(d79Var, zdf.e(24, 24, 17));
        fl9 fl9Var = new fl9(context);
        this.b = fl9Var;
        fl9Var.setLayerType(2, null);
        frameLayout.addView(fl9Var, zdf.e(70, 70, 17));
        addView(frameLayout, zdf.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131753308, null));
        textView.setTextSize(1, 20.0f);
        m7c.X(textView, j6c.A6, null);
        addView(textView, zdf.t(-2, -2, 1, 0, 15, 0, 7));
        mi6 mi6Var = new mi6(getContext(), null);
        this.e = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setGravity(1);
        m7c.X(mi6Var, j6c.d5, null);
        mi6Var.setLineSpacing(mi6Var.getLineSpacingExtra(), mi6Var.getLineSpacingMultiplier() * 1.1f);
        addView(mi6Var, zdf.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        fl9 fl9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(ep7.s1(ztc.w0).M0(Long.valueOf(-gl3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        i83 i83Var = i83.f;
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
            fl9 fl9Var2 = (fl9) frameLayout.getChildAt(i5);
            if (fl9Var2.getTag() == null) {
                arrayList6.add(fl9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            fl9 fl9Var3 = new fl9(getContext());
            fl9Var3.setLayerType(2, null);
            fl9Var3.d = chat4;
            ld0 ld0Var = fl9Var3.e;
            ld0Var.p(chat4);
            fl9Var3.a.g(chat4, ld0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(fl9Var3, i, zdf.e(70, 70, 17));
            fl9Var3.setTranslationX(cm.M(23.0f) * (-size5));
            fl9Var3.setAlpha(0.0f);
            fl9Var3.setScaleX(0.1f);
            fl9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            fl9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(i83Var).setDuration(200L).start();
            if (size5 == 0) {
                jw jwVar = fl9Var3.b;
                jwVar.setScaleY(1.0f);
                jwVar.setScaleX(1.0f);
                jwVar.setAlpha(1.0f);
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
                    fl9Var = (fl9) obj6;
                    if (fl9Var.d == chat5) {
                        break;
                    }
                } else {
                    fl9Var = null;
                    break;
                }
            }
            if (fl9Var != null) {
                fl9Var.setTag("REMOVED");
                fl9Var.animate().alpha(0.0f).translationXBy(cm.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(i83Var).setDuration(200L).setListener(new gl9(this, fl9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    fl9 fl9Var4 = (fl9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (fl9Var4 != fl9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        fl9Var4.animate().translationX((-(size9 - i10)) * cm.M(23.0f)).setInterpolator(i83Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (y40.g(i8, arrayList6) == fl9Var && arrayList6.size() > i8) {
                    ((fl9) y40.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((fl9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((fl9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(i83Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        fl9 fl9Var5 = this.b;
        if (fl9Var5.d == null) {
            fl9Var5.d = chat;
            ld0 ld0Var2 = fl9Var5.e;
            ld0Var2.p(chat);
            fl9Var5.a.g(chat, ld0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(i83Var).translationX(cm.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(i83Var).translationX(0.0f).setDuration(200L).start();
        }
        fl9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(i83Var).translationX(0.0f).setDuration(200L).start();
            fl9Var5.animate().setInterpolator(i83Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(i83Var).translationX(-cm.M(48.0f)).setDuration(200L).start();
        fl9Var5.animate().setInterpolator(i83Var).translationX(cm.M(48.0f)).setDuration(200L).start();
    }
}
