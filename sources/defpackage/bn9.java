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
public final class bn9 extends LinearLayout {
    public final ArrayList a;
    public final zm9 b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final vj6 e;

    public bn9(Context context) {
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
        frameLayout.addView(frameLayout2, mgf.d(-1, 70.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        p89 p89Var = new p89(context, (byte) 2);
        ImageView imageView = new ImageView(p89Var.getContext());
        imageView.setImageResource(2131232071);
        n9c.s(imageView, l8c.y6, null, PorterDuff.Mode.SRC_ATOP);
        p89Var.addView(imageView);
        frameLayout.addView(p89Var, mgf.e(24, 24, 17));
        zm9 zm9Var = new zm9(context);
        this.b = zm9Var;
        zm9Var.setLayerType(2, null);
        frameLayout.addView(zm9Var, mgf.e(70, 70, 17));
        addView(frameLayout, mgf.k(0.0f, 15.0f, 0.0f, 0.0f, -1, 70));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setText(xo6.M0(2131753276, null));
        textView.setTextSize(1, 20.0f);
        n9c.X(textView, l8c.A6, null);
        addView(textView, mgf.t(-2, -2, 1, 0, 15, 0, 7));
        vj6 vj6Var = new vj6(getContext(), null);
        this.e = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setGravity(1);
        n9c.X(vj6Var, l8c.d5, null);
        vj6Var.setLineSpacing(vj6Var.getLineSpacingExtra(), vj6Var.getLineSpacingMultiplier() * 1.1f);
        addView(vj6Var, mgf.t(-2, -2, 1, 28, 0, 28, 18));
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        ArrayList arrayList2;
        FrameLayout frameLayout;
        zm9 zm9Var;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(pq7.v1(hwc.w0).N0(Long.valueOf(-km3.n(((TL_stories.TL_myBoost) obj).peer))));
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        m93 m93Var = m93.f;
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
            zm9 zm9Var2 = (zm9) frameLayout.getChildAt(i5);
            if (zm9Var2.getTag() == null) {
                arrayList6.add(zm9Var2);
            }
            i5++;
        }
        int size4 = arrayList5.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj4 = arrayList5.get(i6);
            i6++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj4;
            zm9 zm9Var3 = new zm9(getContext());
            zm9Var3.setLayerType(2, null);
            zm9Var3.d = chat4;
            le0 le0Var = zm9Var3.e;
            le0Var.p(chat4);
            zm9Var3.a.g(chat4, le0Var);
            int size5 = arrayList6.size();
            frameLayout.addView(zm9Var3, i, mgf.e(70, 70, 17));
            zm9Var3.setTranslationX(cn.M(23.0f) * (-size5));
            zm9Var3.setAlpha(0.0f);
            zm9Var3.setScaleX(0.1f);
            zm9Var3.setScaleY(0.1f);
            ArrayList arrayList7 = arrayList5;
            zm9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setInterpolator(m93Var).setDuration(200L).start();
            if (size5 == 0) {
                jx jxVar = zm9Var3.b;
                jxVar.setScaleY(1.0f);
                jxVar.setScaleX(1.0f);
                jxVar.setAlpha(1.0f);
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
                    zm9Var = (zm9) obj6;
                    if (zm9Var.d == chat5) {
                        break;
                    }
                } else {
                    zm9Var = null;
                    break;
                }
            }
            if (zm9Var != null) {
                zm9Var.setTag("REMOVED");
                zm9Var.animate().alpha(0.0f).translationXBy(cn.M(23.0f)).scaleX(0.1f).scaleY(0.1f).setInterpolator(m93Var).setDuration(200L).setListener(new an9(this, zm9Var)).start();
                int size8 = arrayList6.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size8) {
                    Object obj7 = arrayList6.get(i11);
                    i11++;
                    zm9 zm9Var4 = (zm9) obj7;
                    int size9 = arrayList6.size() - 1;
                    if (zm9Var4 != zm9Var) {
                        i10++;
                        frameLayout3 = frameLayout;
                        zm9Var4.animate().translationX((-(size9 - i10)) * cn.M(23.0f)).setInterpolator(m93Var).setDuration(200L).start();
                    } else {
                        frameLayout3 = frameLayout;
                    }
                    frameLayout = frameLayout3;
                    i8 = 1;
                }
                frameLayout2 = frameLayout;
                if (y50.g(i8, arrayList6) == zm9Var && arrayList6.size() > i8) {
                    ((zm9) y50.g(2, arrayList6)).b.setScaleY(0.1f);
                    ((zm9) arrayList6.get(arrayList6.size() - 2)).b.setScaleX(0.1f);
                    ((zm9) arrayList6.get(arrayList6.size() - 2)).b.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).setInterpolator(m93Var).start();
                }
            } else {
                frameLayout2 = frameLayout;
            }
            frameLayout = frameLayout2;
        }
        FrameLayout frameLayout4 = frameLayout;
        zm9 zm9Var5 = this.b;
        if (zm9Var5.d == null) {
            zm9Var5.d = chat;
            le0 le0Var2 = zm9Var5.e;
            le0Var2.p(chat);
            zm9Var5.a.g(chat, le0Var2);
        }
        arrayList2.removeAll(arrayList4);
        arrayList2.addAll(arrayList8);
        FrameLayout frameLayout5 = this.c;
        frameLayout5.animate().cancel();
        if (!arrayList2.isEmpty() && arrayList2.size() != 1) {
            frameLayout5.animate().setInterpolator(m93Var).translationX(cn.M(11.5f) * (arrayList2.size() - 1)).setDuration(200L).start();
        } else {
            frameLayout5.animate().setInterpolator(m93Var).translationX(0.0f).setDuration(200L).start();
        }
        zm9Var5.animate().cancel();
        frameLayout4.animate().cancel();
        if (arrayList2.isEmpty()) {
            frameLayout4.animate().setInterpolator(m93Var).translationX(0.0f).setDuration(200L).start();
            zm9Var5.animate().setInterpolator(m93Var).translationX(0.0f).setDuration(200L).start();
            return;
        }
        frameLayout4.animate().setInterpolator(m93Var).translationX(-cn.M(48.0f)).setDuration(200L).start();
        zm9Var5.animate().setInterpolator(m93Var).translationX(cn.M(48.0f)).setDuration(200L).start();
    }
}
