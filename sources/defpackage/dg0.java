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
public final class dg0 implements Runnable {
    public final byte a;
    public int b;
    public final Object c;

    public dg0(ChatActivityEnterView chatActivityEnterView) {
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
                gg0 gg0Var = (gg0) obj;
                if (gg0Var.a && gg0Var.getParent() != null && this.b == gg0Var.c) {
                    gg0Var.a = false;
                    if (gg0Var.q()) {
                        try {
                            gg0Var.performHapticFeedback(0);
                        } catch (Exception unused) {
                        }
                        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                        gg0Var.onTouchEvent(obtain);
                        obtain.recycle();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                oz1 oz1Var = chatActivityEnterView.V0;
                if (oz1Var != null && (currentPage = oz1Var.getCurrentPage()) != this.b) {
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
                eg2 eg2Var = (eg2) obj;
                zc9 layoutManager = eg2Var.r1.getLayoutManager();
                if (layoutManager != null) {
                    if (i2 > eg2Var.F1) {
                        max = Math.min(i2 + 1, eg2Var.m1.d.size() - 1);
                    } else {
                        max = Math.max(i2 - 1, 0);
                    }
                    zf2 zf2Var = eg2Var.w1;
                    zf2Var.a = max;
                    layoutManager.v0(zf2Var);
                }
                eg2Var.F1 = i2;
                return;
            case 3:
                int i3 = this.b;
                y38 y38Var = (y38) obj;
                if (((dg0) y38Var.f) == this) {
                    ArrayList arrayList = new ArrayList();
                    TextView textView = (TextView) ((ArrayList) y38Var.b).get(i3);
                    Property property = View.SCALE_X;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                    Property property2 = View.SCALE_Y;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property2, 0.0f));
                    Property property3 = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(textView, property3, 0.0f));
                    TextView textView2 = (TextView) ((ArrayList) y38Var.c).get(i3);
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property2, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property3, 1.0f));
                    AnimatorSet animatorSet = new AnimatorSet();
                    y38Var.e = animatorSet;
                    animatorSet.setDuration(150L);
                    ((AnimatorSet) y38Var.e).playTogether(arrayList);
                    ((AnimatorSet) y38Var.e).addListener(new zd5(this, (byte) 27));
                    ((AnimatorSet) y38Var.e).start();
                    return;
                }
                return;
            case 4:
                qka qkaVar = (qka) obj;
                if (qkaVar.a && qkaVar.getParent() != null && this.b == qkaVar.c) {
                    qkaVar.a = false;
                    try {
                        qkaVar.performHapticFeedback(0);
                    } catch (Exception unused2) {
                    }
                    int i4 = qkaVar.h;
                    if (i4 >= 0) {
                        qkaVar.y.c(((CharSequence) qkaVar.F.get(i4)).toString(), true);
                    }
                    MotionEvent obtain2 = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    qkaVar.onTouchEvent(obtain2);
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

    public dg0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public dg0(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.c = viewGroup;
    }
}
