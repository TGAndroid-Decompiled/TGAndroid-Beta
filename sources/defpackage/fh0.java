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
public final class fh0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public fh0(ChatActivityEnterView chatActivityEnterView) {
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
                hh0 hh0Var = (hh0) obj;
                if (hh0Var.a && hh0Var.getParent() != null && this.b == hh0Var.c) {
                    hh0Var.a = false;
                    if (hh0Var.o()) {
                        try {
                            hh0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        hh0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                oz1 oz1Var = chatActivityEnterView.Y0;
                if (oz1Var != null && (currentPage = oz1Var.getCurrentPage()) != this.b) {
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
                        chatActivityEnterView.Q(true);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                int i2 = this.b;
                hg2 hg2Var = (hg2) obj;
                vf9 layoutManager = hg2Var.u1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > hg2Var.I1) {
                        max = Math.min(i2 + 1, hg2Var.p1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    cg2 cg2Var = hg2Var.z1;
                    cg2Var.a = max;
                    layoutManager.v0(cg2Var);
                }
                hg2Var.I1 = i2;
                return;
            case 3:
                int i3 = this.b;
                v78 v78Var = (v78) obj;
                if (((fh0) v78Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) v78Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) v78Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    v78Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) v78Var.e).playTogether(arrayList);
                    ((AnimatorSet) v78Var.e).addListener(new gx7(this, (byte) 7));
                    ((AnimatorSet) v78Var.e).start();
                    return;
                }
                return;
            case 4:
                kna knaVar = (kna) obj;
                if (knaVar.a && knaVar.getParent() != null && this.b == knaVar.c) {
                    knaVar.a = false;
                    try {
                        knaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = knaVar.h;
                    if (i4 >= 0) {
                        knaVar.y.e(((CharSequence) knaVar.I.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    knaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((e4g) obj).b(this.b);
                return;
            default:
                ((yii) obj).H.b(this.b);
                return;
        }
    }

    public fh0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public fh0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
