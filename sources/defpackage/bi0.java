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
public final class bi0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public bi0(ChatActivityEnterView chatActivityEnterView) {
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
                di0 di0Var = (di0) obj;
                if (di0Var.a && di0Var.getParent() != null && this.b == di0Var.c) {
                    di0Var.a = false;
                    if (di0Var.l()) {
                        try {
                            di0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        di0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                o12 o12Var = chatActivityEnterView.Y0;
                if (o12Var != null && (currentPage = o12Var.getCurrentPage()) != this.b) {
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
                            chatActivityEnterView.f2(i, true);
                            chatActivityEnterView.S();
                        } else if (!z) {
                            chatActivityEnterView.g2(false, true, false, true);
                        }
                    }
                    if (z3 != chatActivityEnterView.p4 || z4 != chatActivityEnterView.q4) {
                        chatActivityEnterView.R(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i2 = this.b;
                aj2 aj2Var = (aj2) obj;
                go9 layoutManager = aj2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > aj2Var.I1) {
                        max = Math.min(i2 + 1, aj2Var.p1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    ui2 ui2Var = aj2Var.z1;
                    ui2Var.a = max;
                    layoutManager.v0(ui2Var);
                }
                aj2Var.I1 = i2;
                return;
            case 3:
                int i3 = this.b;
                ve8 ve8Var = (ve8) obj;
                if (((bi0) ve8Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) ve8Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) ve8Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    ve8Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) ve8Var.e).playTogether(arrayList);
                    ((AnimatorSet) ve8Var.e).addListener(new a58(this, (byte) 6));
                    ((AnimatorSet) ve8Var.e).start();
                    return;
                }
                return;
            case 4:
                cxa cxaVar = (cxa) obj;
                if (cxaVar.a && cxaVar.getParent() != null && this.b == cxaVar.c) {
                    cxaVar.a = false;
                    try {
                        cxaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = cxaVar.h;
                    if (i4 >= 0) {
                        cxaVar.y.c(((CharSequence) cxaVar.I.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    cxaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((ftd) obj).b(this.b);
                return;
            default:
                ((b8g) obj).H.b(this.b);
                return;
        }
    }

    public bi0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public bi0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
