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
public final class qf0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public qf0(ChatActivityEnterView chatActivityEnterView) {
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
                tf0 tf0Var = (tf0) obj;
                if (tf0Var.a && tf0Var.getParent() != null && this.b == tf0Var.c) {
                    tf0Var.a = false;
                    if (tf0Var.q()) {
                        try {
                            tf0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        tf0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                bz1 bz1Var = chatActivityEnterView.V0;
                if (bz1Var != null && (currentPage = bz1Var.getCurrentPage()) != this.b) {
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
                            chatActivityEnterView.R();
                        } else if (!z) {
                            chatActivityEnterView.a2(false, true, false, true);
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
                rf2 rf2Var = (rf2) obj;
                jc9 layoutManager = rf2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > rf2Var.F1) {
                        max = Math.min(i2 + 1, rf2Var.m1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    mf2 mf2Var = rf2Var.w1;
                    mf2Var.a = max;
                    layoutManager.v0(mf2Var);
                }
                rf2Var.F1 = i2;
                return;
            case 3:
                int i3 = this.b;
                j38 j38Var = (j38) obj;
                if (((qf0) j38Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) j38Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) j38Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    j38Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) j38Var.e).playTogether(arrayList);
                    ((AnimatorSet) j38Var.e).addListener(new gd5(this, (byte) 27));
                    ((AnimatorSet) j38Var.e).start();
                    return;
                }
                return;
            case 4:
                aka akaVar = (aka) obj;
                if (akaVar.a && akaVar.getParent() != null && this.b == akaVar.c) {
                    akaVar.a = false;
                    try {
                        akaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = akaVar.h;
                    if (i4 >= 0) {
                        akaVar.y.c(((CharSequence) akaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    akaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((dcd) obj).b(this.b);
                return;
            default:
                ((frf) obj).H.b(this.b);
                return;
        }
    }

    public qf0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public qf0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
