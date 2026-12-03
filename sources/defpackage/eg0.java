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
public final class eg0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public eg0(ChatActivityEnterView chatActivityEnterView) {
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
                hg0 hg0Var = (hg0) obj;
                if (hg0Var.a && hg0Var.getParent() != null && this.b == hg0Var.c) {
                    hg0Var.a = false;
                    if (hg0Var.q()) {
                        try {
                            hg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        hg0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                pz1 pz1Var = chatActivityEnterView.V0;
                if (pz1Var != null && (currentPage = pz1Var.getCurrentPage()) != this.b) {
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
                fg2 fg2Var = (fg2) obj;
                ad9 layoutManager = fg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > fg2Var.F1) {
                        max = Math.min(i2 + 1, fg2Var.m1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    ag2 ag2Var = fg2Var.w1;
                    ag2Var.a = max;
                    layoutManager.v0(ag2Var);
                }
                fg2Var.F1 = i2;
                return;
            case 3:
                int i3 = this.b;
                z38 z38Var = (z38) obj;
                if (((eg0) z38Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) z38Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) z38Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    z38Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) z38Var.e).playTogether(arrayList);
                    ((AnimatorSet) z38Var.e).addListener(new be5(this, (byte) 27));
                    ((AnimatorSet) z38Var.e).start();
                    return;
                }
                return;
            case 4:
                rka rkaVar = (rka) obj;
                if (rkaVar.a && rkaVar.getParent() != null && this.b == rkaVar.c) {
                    rkaVar.a = false;
                    try {
                        rkaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = rkaVar.h;
                    if (i4 >= 0) {
                        rkaVar.y.c(((CharSequence) rkaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    rkaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((cdd) obj).b(this.b);
                return;
            default:
                ((fsf) obj).H.b(this.b);
                return;
        }
    }

    public eg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public eg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
