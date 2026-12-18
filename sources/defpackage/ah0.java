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
public final class ah0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public ah0(ChatActivityEnterView chatActivityEnterView) {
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
                ch0 ch0Var = (ch0) obj;
                if (ch0Var.a && ch0Var.getParent() != null && this.b == ch0Var.c) {
                    ch0Var.a = false;
                    if (ch0Var.p()) {
                        try {
                            ch0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        ch0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                s02 s02Var = chatActivityEnterView.Y0;
                if (s02Var != null && (currentPage = s02Var.getCurrentPage()) != this.b) {
                    this.b = currentPage;
                    boolean z3 = chatActivityEnterView.p4;
                    int i = 2;
                    if (currentPage != 1 && currentPage != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    chatActivityEnterView.p4 = z;
                    boolean z4 = chatActivityEnterView.q4;
                    if (currentPage == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    chatActivityEnterView.q4 = z2;
                    if (chatActivityEnterView.r4) {
                        if (chatActivityEnterView.J2 != 0) {
                            if (currentPage != 0) {
                                i = 1;
                            }
                            chatActivityEnterView.b2(i, true);
                            chatActivityEnterView.R();
                        } else if (!z) {
                            chatActivityEnterView.c2(false, true, false, true);
                        }
                    }
                    if (z3 != chatActivityEnterView.p4 || z4 != chatActivityEnterView.q4) {
                        chatActivityEnterView.P(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i2 = this.b;
                yh2 yh2Var = (yh2) obj;
                nn9 layoutManager = yh2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > yh2Var.I1) {
                        max = Math.min(i2 + 1, yh2Var.p1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    th2 th2Var = yh2Var.z1;
                    th2Var.a = max;
                    layoutManager.v0(th2Var);
                }
                yh2Var.I1 = i2;
                return;
            case 3:
                int i3 = this.b;
                he8 he8Var = (he8) obj;
                if (((ah0) he8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) he8Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) he8Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    he8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) he8Var.e).playTogether(arrayList);
                    ((AnimatorSet) he8Var.e).addListener(new ra8(this, (byte) 4));
                    ((AnimatorSet) he8Var.e).start();
                    return;
                }
                return;
            case 4:
                mwa mwaVar = (mwa) obj;
                if (mwaVar.a && mwaVar.getParent() != null && this.b == mwaVar.c) {
                    mwaVar.a = false;
                    try {
                        mwaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = mwaVar.h;
                    if (i4 >= 0) {
                        mwaVar.y.c(((CharSequence) mwaVar.I.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    mwaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((bsd) obj).b(this.b);
                return;
            default:
                ((y6g) obj).H.b(this.b);
                return;
        }
    }

    public ah0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public ah0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
