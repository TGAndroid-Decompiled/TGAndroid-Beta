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
public final class aa9 extends LinearLayout {
    public final ArrayList a;
    public final y99 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final t96 e;

    public aa9(Context context) {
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
        frameLayout.addView(frameLayout2, vxe.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        bw8 bw8Var = new bw8(context, (byte) 2);
        ImageView imageView = new ImageView(bw8Var.getContext());
        imageView.setImageResource(2131232064);
        cub.s(imageView, etb.E6, null, PorterDuff.Mode.SRC_ATOP);
        bw8Var.addView(imageView);
        frameLayout.addView(bw8Var, vxe.e(24, 24, 17));
        y99 y99Var = new y99(context);
        this.b = y99Var;
        y99Var.setLayerType(2, null);
        frameLayout.addView(y99Var, vxe.e(70, 70, 17));
        addView(frameLayout, vxe.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131753306, null));
        textView.setTextSize(1, 20.0f);
        cub.X(textView, etb.G6, null);
        addView(textView, vxe.t(-2, -2, 1, 0, 15, 0, 7));
        t96 t96Var = new t96(getContext(), null);
        this.e = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(1);
        cub.X(t96Var, etb.j5, null);
        t96Var.setLineSpacing(t96Var.getLineSpacingExtra(), t96Var.getLineSpacingMultiplier() * 1.1f);
        addView(t96Var, vxe.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        y99 y99Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(fg7.s1(dgc.t0).M0(Long.valueOf(-bh3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        q53 q53Var = q53.f;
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
            y99 y99Var2 = (y99) frameLayout.getChildAt(i5);
            if (y99Var2.getTag() == null) {
                arrayList6.add(y99Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            y99 y99Var3 = new y99(getContext());
            y99Var3.setLayerType(2, null);
            y99Var3.d = chat4;
            bc0 bc0Var = y99Var3.e;
            bc0Var.p(chat4);
            y99Var3.a.g(chat4, bc0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(y99Var3, i, vxe.e(70, 70, 17));
            y99Var3.setTranslationX(gl.M(23.0f) * (-size5));
            y99Var3.setAlpha(0.0f);
            y99Var3.setScaleX(0.1f);
            y99Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            y99Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(q53Var).setDuration(200L).start();
            if (size5 == 0) {
                jv jvVar = y99Var3.b;
                jvVar.setScaleY(1.0f);
                jvVar.setScaleX(1.0f);
                jvVar.setAlpha(1.0f);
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
                    y99Var = (y99) obj6;
                    if (y99Var.d == chat5) {
                        break;
                    }
                } else {
                    y99Var = null;
                    break;
                }
            }
            if (y99Var != null) {
                y99Var.setTag("REMOVED");
                y99Var.animate().alpha(0.0f).translationXBy(gl.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(q53Var).setDuration(200L).setListener(new z99(this, y99Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    y99 y99Var4 = (y99) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (y99Var4 != y99Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        y99Var4.animate().translationX((-(size9 - i10)) * gl.M(23.0f)).setInterpolator(q53Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (m00.g(i8, arrayList6) == y99Var && arrayList6.size() > i8) {
                    ((y99) m00.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((y99) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((y99) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(q53Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        y99 y99Var5 = this.b;
        if (y99Var5.d == null) {
            y99Var5.d = chat;
            bc0 bc0Var2 = y99Var5.e;
            bc0Var2.p(chat);
            y99Var5.a.g(chat, bc0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(q53Var).translationX(gl.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(q53Var).translationX(0.0f).setDuration(200L).start();
        }
        y99Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(q53Var).translationX(0.0f).setDuration(200L).start();
            y99Var5.animate().setInterpolator(q53Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(q53Var).translationX(-gl.M(48.0f)).setDuration(200L).start();
        y99Var5.animate().setInterpolator(q53Var).translationX(gl.M(48.0f)).setDuration(200L).start();
    }
}
