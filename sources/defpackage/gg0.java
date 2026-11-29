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
public final class gg0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public gg0(ChatActivityEnterView chatActivityEnterView) {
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
                jg0 jg0Var = (jg0) obj;
                if (jg0Var.a && jg0Var.getParent() != null && this.b == jg0Var.c) {
                    jg0Var.a = false;
                    if (jg0Var.q()) {
                        try {
                            jg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        jg0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                mz1 mz1Var = chatActivityEnterView.V0;
                if (mz1Var != null && (currentPage = mz1Var.getCurrentPage()) != this.b) {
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
                            chatActivityEnterView.b2(i, true);
                            chatActivityEnterView.Q();
                        } else if (!z) {
                            chatActivityEnterView.c2(false, true, false, true);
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
                uf2 uf2Var = (uf2) obj;
                ia9 layoutManager = uf2Var.v1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > uf2Var.J1) {
                        max = Math.min(i2 + 1, uf2Var.q1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    pf2 pf2Var = uf2Var.A1;
                    pf2Var.a = max;
                    layoutManager.v0(pf2Var);
                }
                uf2Var.J1 = i2;
                return;
            case 3:
                int i3 = this.b;
                j18 j18Var = (j18) obj;
                if (((gg0) j18Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) j18Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) j18Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    j18Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) j18Var.e).playTogether(arrayList);
                    ((AnimatorSet) j18Var.e).addListener(new zb5(this, (byte) 27));
                    ((AnimatorSet) j18Var.e).start();
                    return;
                }
                return;
            case 4:
                wha whaVar = (wha) obj;
                if (whaVar.a && whaVar.getParent() != null && this.b == whaVar.c) {
                    whaVar.a = false;
                    try {
                        whaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = whaVar.h;
                    if (i4 >= 0) {
                        whaVar.y.c(((CharSequence) whaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    whaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((u9d) obj).b(this.b);
                return;
            default:
                ((xof) obj).H.b(this.b);
                return;
        }
    }

    public gg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public gg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
