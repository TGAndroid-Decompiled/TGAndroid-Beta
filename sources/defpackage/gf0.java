package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class gf0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public gf0(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 1;
        this.c = chatActivityEnterView;
        this.b = -1;
    }

    @Override
    public final void run() {
        int currentPage;
        boolean z;
        boolean z2;
        int max;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                jf0 jf0Var = (jf0) obj;
                if (jf0Var.a && jf0Var.getParent() != null && this.b == jf0Var.c) {
                    jf0Var.a = false;
                    if (jf0Var.q()) {
                        try {
                            jf0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        jf0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                py1 py1Var = chatActivityEnterView.V0;
                if (py1Var != null && (currentPage = py1Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z3 = chatActivityEnterView.m4;
                    int i = 2;
                    if (currentPage != 1 && currentPage != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    chatActivityEnterView.m4 = z;
                    boolean z4 = chatActivityEnterView.n4;
                    if (currentPage == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    chatActivityEnterView.n4 = z2;
                    if (chatActivityEnterView.o4) {
                        if (chatActivityEnterView.G2 != 0) {
                            if (currentPage != 0) {
                                i = 1;
                            }
                            chatActivityEnterView.Z1(i, true);
                            chatActivityEnterView.Q();
                        } else if (!z) {
                            chatActivityEnterView.a2(false, true, false, true);
                        }
                    }
                    if (z3 != chatActivityEnterView.m4 || z4 != chatActivityEnterView.n4) {
                        chatActivityEnterView.P(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i2 = this.b;
                xe2 xe2Var = (xe2) obj;
                y99 layoutManager = xe2Var.v1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > xe2Var.J1) {
                        max = Math.min(i2 + 1, xe2Var.q1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    se2 se2Var = xe2Var.A1;
                    se2Var.a = max;
                    layoutManager.v0(se2Var);
                }
                xe2Var.J1 = i2;
                return;
            case 3:
                int i3 = this.b;
                z08 z08Var = (z08) obj;
                if (((gf0) z08Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) z08Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) z08Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    z08Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) z08Var.e).playTogether(arrayList);
                    ((AnimatorSet) z08Var.e).addListener(new yd5(this, (byte) 25));
                    ((AnimatorSet) z08Var.e).start();
                    return;
                }
                return;
            case 4:
                pha phaVar = (pha) obj;
                if (phaVar.a && phaVar.getParent() != null && this.b == phaVar.c) {
                    phaVar.a = false;
                    try {
                        phaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = phaVar.h;
                    if (i4 >= 0) {
                        phaVar.y.c(((CharSequence) phaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    phaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((i9d) obj).b(this.b);
                return;
            default:
                ((lof) obj).H.b(this.b);
                return;
        }
    }

    public gf0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public gf0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
