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
public final class og0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public og0(ChatActivityEnterView chatActivityEnterView) {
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
                rg0 rg0Var = (rg0) obj;
                if (rg0Var.a && rg0Var.getParent() != null && this.b == rg0Var.c) {
                    rg0Var.a = false;
                    if (rg0Var.p()) {
                        try {
                            rg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        rg0Var.onTouchEvent(obtain);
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
                mg2 mg2Var = (mg2) obj;
                kf9 layoutManager = mg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > mg2Var.F1) {
                        max = Math.min(i2 + 1, mg2Var.m1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    hg2 hg2Var = mg2Var.w1;
                    hg2Var.a = max;
                    layoutManager.v0(hg2Var);
                }
                mg2Var.F1 = i2;
                return;
            case 3:
                int i3 = this.b;
                l68 l68Var = (l68) obj;
                if (((og0) l68Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) l68Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) l68Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    l68Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) l68Var.e).playTogether(arrayList);
                    ((AnimatorSet) l68Var.e).addListener(new j48(this, (byte) 3));
                    ((AnimatorSet) l68Var.e).start();
                    return;
                }
                return;
            case 4:
                zma zmaVar = (zma) obj;
                if (zmaVar.a && zmaVar.getParent() != null && this.b == zmaVar.c) {
                    zmaVar.a = false;
                    try {
                        zmaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = zmaVar.h;
                    if (i4 >= 0) {
                        zmaVar.y.c(((CharSequence) zmaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    zmaVar.onTouchEvent(obtain2);
                    obtain2.recycle();
                    return;
                }
                return;
            case 5:
                ((jfd) obj).b(this.b);
                return;
            default:
                ((luf) obj).H.b(this.b);
                return;
        }
    }

    public og0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public og0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
