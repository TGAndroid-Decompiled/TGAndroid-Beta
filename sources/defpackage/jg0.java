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
public final class jg0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public jg0(ChatActivityEnterView chatActivityEnterView) {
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
                mg0 mg0Var = (mg0) obj;
                if (mg0Var.a && mg0Var.getParent() != null && this.b == mg0Var.c) {
                    mg0Var.a = false;
                    if (mg0Var.p()) {
                        try {
                            mg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        mg0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                tz1 tz1Var = chatActivityEnterView.V0;
                if (tz1Var != null && (currentPage = tz1Var.getCurrentPage()) != this.b) {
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
                            chatActivityEnterView.Y1(i, true);
                            chatActivityEnterView.R();
                        } else if (!z) {
                            chatActivityEnterView.Z1(false, true, false, true);
                        }
                    }
                    if (z3 != chatActivityEnterView.m4 || z4 != chatActivityEnterView.n4) {
                        chatActivityEnterView.Q(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i2 = this.b;
                jg2 jg2Var = (jg2) obj;
                pe9 layoutManager = jg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > jg2Var.F1) {
                        max = Math.min(i2 + 1, jg2Var.m1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    eg2 eg2Var = jg2Var.w1;
                    eg2Var.a = max;
                    layoutManager.v0(eg2Var);
                }
                jg2Var.F1 = i2;
                return;
            case 3:
                int i3 = this.b;
                q58 q58Var = (q58) obj;
                if (((jg0) q58Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) q58Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) q58Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    q58Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) q58Var.e).playTogether(arrayList);
                    ((AnimatorSet) q58Var.e).addListener(new m58(this, (byte) 1));
                    ((AnimatorSet) q58Var.e).start();
                    return;
                }
                return;
            case 4:
                kma kmaVar = (kma) obj;
                if (kmaVar.a && kmaVar.getParent() != null && this.b == kmaVar.c) {
                    kmaVar.a = false;
                    try {
                        kmaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = kmaVar.h;
                    if (i4 >= 0) {
                        kmaVar.y.c(((CharSequence) kmaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    kmaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((xed) obj).b(this.b);
                return;
            default:
                ((auf) obj).H.b(this.b);
                return;
        }
    }

    public jg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public jg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
