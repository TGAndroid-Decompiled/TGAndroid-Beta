package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.text.style.URLSpan;
import android.util.LongSparseArray;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public final class aj7 extends FrameLayout {
    public static final int h0 = 0;
    public final c8 H;
    public final fj7 I;
    public final FrameLayout J;
    public final fj7 K;
    public final fj7 L;
    public final int M;
    public final bb7 N;
    public boolean O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public AnimatorSet T;
    public final Rect U;
    public int V;
    public float W;
    public final int a;
    public int a0;
    public final ac1 b;
    public boolean b0;
    public final ni7 c;
    public boolean c0;
    public final x6c d;
    public int d0;
    public final ui7 e;
    public int e0;
    public final ew f;
    public boolean f0;
    public final gj7 g0;
    public final wi7 h;
    public final lt n;
    public hi7 r;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout s;
    public final ti7 w;
    public final ti7 x;
    public final c8 y;

    public aj7(defpackage.gj7 r36, android.content.Context r37, int r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj7.<init>(gj7, android.content.Context, int):void");
    }

    public final fi7 a(fi7 fi7Var) {
        ai7 ai7Var;
        ji7 ji7Var = this.g0.d;
        hi7 hi7Var = ji7Var.a;
        if (hi7Var != null) {
            LongSparseArray longSparseArray = hi7Var.d;
            if (longSparseArray != null && longSparseArray.size() > 0 && (ai7Var = (ai7) ji7Var.a.d.valueAt(0)) != null) {
                if (ai7Var.i) {
                    if (fi7Var != null) {
                        return fi7Var;
                    }
                    nx1 nx1Var = ji7Var.d;
                    if (nx1Var != null) {
                        return nx1Var.a;
                    }
                }
                return ai7Var.h;
            }
            return (fi7) ji7Var.a.e.get(0);
        }
        return null;
    }

    public final View b() {
        View childAt;
        fi7 a = a(null);
        if (a != null) {
            int i = 0;
            while (true) {
                ew ewVar = this.f;
                if (i >= ewVar.getChildCount()) {
                    break;
                }
                childAt = ewVar.getChildAt(i);
                ax5 ax5Var = (ax5) childAt;
                if (ax5Var.getMessageObject() == null || (ax5Var.getMessageObject() != a && ax5Var.getMessageObject().i1() != a.i1())) {
                    i++;
                }
            }
            return childAt;
        }
        return null;
    }

    public final ai7 c(fi7 fi7Var) {
        if (fi7Var.g1() != 0) {
            ai7 ai7Var = (ai7) this.r.d.get(fi7Var.g1());
            if (ai7Var == null || (ai7Var.d.size() > 1 && ai7Var.e(fi7Var) != null)) {
                return ai7Var;
            }
            return null;
        }
        return null;
    }

    public final boolean d(eg2 eg2Var) {
        fi7 a;
        if (eg2Var != null && eg2Var.getMessageObject() != null && (a = a(null)) != null) {
            if (eg2Var.getMessageObject() == a || eg2Var.getMessageObject().i1() == a.i1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(float f, int i) {
        boolean z = this.g0.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ac1 ac1Var = this.b;
        ni7 ni7Var = this.c;
        if (z) {
            ni7Var.setTranslationY(0.0f);
            ac1Var.invalidateOutline();
            ac1Var.setTranslationY(0.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY(0.0f);
        } else {
            ni7Var.setTranslationY(i);
            ac1Var.invalidateOutline();
            ac1Var.setTranslationY(f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((f + ac1Var.getMeasuredHeight()) - cn.M(2.0f));
        }
        float x = ac1Var.getX();
        x6c x6cVar = this.d;
        x6cVar.setTranslationX(x);
        x6cVar.setTranslationY(ac1Var.getY());
    }

    public final void f() {
        gj7 gj7Var = this.g0;
        new d61(gj7Var, gj7Var.J).I(2131624012, xo6.M0(2131745998, null), xo6.M0(2131745997, null)).j();
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        int i3;
        float f4;
        float f5;
        float f6;
        int i4 = 0;
        if (this.g0.b) {
            z = false;
        }
        if (!z2 || this.S != z) {
            this.S = z;
            AnimatorSet animatorSet = this.T;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.T = null;
            }
            c8 c8Var = this.H;
            c8 c8Var2 = this.y;
            ti7 ti7Var = this.x;
            ti7 ti7Var2 = this.w;
            float f7 = 0.0f;
            if (z2) {
                this.T = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                if (ti7Var2 != null) {
                    ti7Var2.setVisibility(0);
                    if (!z) {
                        f6 = 1.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ti7Var2, property, f6));
                }
                if (ti7Var != null) {
                    ti7Var.setVisibility(0);
                    if (z) {
                        f5 = 1.0f;
                    } else {
                        f5 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(ti7Var, property, f5));
                }
                if (c8Var2 != null) {
                    c8Var2.setVisibility(0);
                    if (!z) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var2, property, f4));
                }
                if (c8Var != null) {
                    c8Var.setVisibility(0);
                    if (z) {
                        f7 = 1.0f;
                    }
                    arrayList.add(ObjectAnimator.ofFloat(c8Var, property, f7));
                }
                this.T.playTogether(arrayList);
                this.T.setDuration(360L);
                this.T.setInterpolator(m93.h);
                this.T.addListener(new yp4((byte) 13, this, z));
                this.T.start();
                return;
            }
            if (ti7Var2 != null) {
                if (!z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ti7Var2.setAlpha(f3);
                if (!z) {
                    i3 = 0;
                } else {
                    i3 = 4;
                }
                ti7Var2.setVisibility(i3);
            }
            if (ti7Var != null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ti7Var.setAlpha(f2);
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                ti7Var.setVisibility(i2);
            }
            if (c8Var2 != null) {
                if (!z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                c8Var2.setAlpha(f);
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                c8Var2.setVisibility(i);
            }
            if (c8Var != null) {
                if (z) {
                    f7 = 1.0f;
                }
                c8Var.setAlpha(f7);
                if (!z) {
                    i4 = 4;
                }
                c8Var.setVisibility(i4);
            }
        }
    }

    public final void h(eg2 eg2Var) {
        URLSpan uRLSpan;
        TLRPC.WebPage webPage;
        if (this.a == 2) {
            ji7 ji7Var = this.g0.d;
            if (!ji7Var.n && (uRLSpan = ji7Var.w) != null && (webPage = ji7Var.v) != null && !(webPage instanceof TLRPC.TL_webPagePending)) {
                eg2Var.F3(uRLSpan);
                return;
            }
        }
        eg2Var.F3(null);
    }

    public final void i() {
        int i;
        int i2;
        gj7 gj7Var = this.g0;
        ji7 ji7Var = gj7Var.d;
        wi7 wi7Var = this.h;
        if (wi7Var.k()) {
            this.c0 = true;
            return;
        }
        for (int i3 = 0; i3 < this.r.f.size(); i3++) {
            fi7 fi7Var = (fi7) this.r.f.get(i3);
            fi7Var.M1 = true;
            fi7Var.i2 = gj7Var.a;
            boolean z = ji7Var.k;
            TLRPC.Message message = fi7Var.k;
            if (!z) {
                i = message.flags | 4;
                message.flags = i;
                fi7Var.h2 = false;
            } else {
                i = message.flags & (-5);
                message.flags = i;
                fi7Var.h2 = true;
            }
            if (this.a == 2) {
                TLRPC.WebPage webPage = ji7Var.v;
                if (webPage != null) {
                    TLRPC.MessageMedia messageMedia = message.media;
                    if (messageMedia == null || messageMedia.webpage != webPage) {
                        message.flags = i | 512;
                        message.media = new TLRPC.TL_messageMediaWebPage();
                        TLRPC.MessageMedia messageMedia2 = fi7Var.k.media;
                        messageMedia2.webpage = ji7Var.v;
                        boolean z2 = ji7Var.q;
                        messageMedia2.force_large_media = !z2;
                        messageMedia2.force_small_media = z2;
                        messageMedia2.manual = true;
                        fi7Var.y = null;
                        fi7Var.p0();
                        fi7Var.p0 = null;
                        fi7Var.q0 = null;
                        fi7Var.n0 = null;
                        fi7Var.o0 = null;
                        fi7Var.s0(true);
                        fi7Var.L(true);
                    }
                } else {
                    message.flags = i & (-513);
                    message.media = null;
                }
            }
            if (ji7Var.l) {
                fi7Var.z = null;
            } else {
                fi7Var.l0();
            }
            if (fi7Var.e4()) {
                ii7 ii7Var = (ii7) fi7Var.k.media;
                TLRPC.PollResults pollResults = ii7Var.results;
                if (ji7Var.l) {
                    i2 = 0;
                } else {
                    i2 = ii7Var.a;
                }
                pollResults.total_voters = i2;
            }
        }
        for (int i4 = 0; i4 < this.r.h.size(); i4++) {
            ((TLRPC.PollAnswerVoters) this.r.h.get(i4)).chosen = !ji7Var.k;
        }
        for (int i5 = 0; i5 < this.r.d.size(); i5++) {
            wi7Var.U((ai7) this.r.d.valueAt(i5));
        }
        this.n.m(0, this.r.f.size());
    }

    public final void j() {
        final int i = this.V;
        final float f = this.W;
        gj7 gj7Var = this.g0;
        boolean z = gj7Var.w;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        ew ewVar = this.f;
        int i2 = 0;
        if (!z) {
            int measuredHeight = ewVar.getMeasuredHeight();
            int i3 = 0;
            for (int i4 = 0; i4 < ewVar.getChildCount(); i4++) {
                View childAt = ewVar.getChildAt(i4);
                if (RecyclerView.U(childAt) != -1) {
                    measuredHeight = Math.min(measuredHeight, childAt.getTop());
                    i3++;
                }
            }
            hi7 hi7Var = this.r;
            if (hi7Var != null && i3 != 0 && i3 <= hi7Var.f.size()) {
                int d = y50.d(4.0f, measuredHeight, 0);
                this.V = d;
                int measuredHeight2 = (ewVar.getMeasuredHeight() - this.V) + d;
                int i5 = cn.q.y;
                if (Build.VERSION.SDK_INT >= 35) {
                    i2 = cn.n;
                }
                this.V = Math.min(measuredHeight2 - ((int) ((((i5 - i2) * 0.8f) - this.d0) - cn.M(8.0f))), this.V);
            } else {
                this.V = 0;
            }
            float x = ds1.x(getMeasuredHeight() - cn.M(16.0f), (this.b.getMeasuredHeight() - this.V) + (this.d0 - cn.M(8.0f)), 2.0f, cn.M(8.0f)) - this.V;
            this.W = x;
            if (x > cn.M(8.0f)) {
                this.W = cn.M(8.0f);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth());
        } else {
            this.W = 0.0f;
            this.V = 0;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationX(cn.M(8.0f) + ewVar.getMeasuredWidth());
        }
        if (!this.O) {
            if (this.V == i && this.W == f) {
                return;
            }
            ValueAnimator valueAnimator = gj7Var.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            gj7Var.h = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f2 = 1.0f - floatValue;
                    aj7 aj7Var = aj7.this;
                    int i6 = (int) ((aj7Var.V * floatValue) + (i * f2));
                    aj7Var.a0 = i6;
                    aj7Var.e((aj7Var.W * floatValue) + (f * f2), i6);
                }
            });
            gj7Var.h.setDuration(250L);
            gj7Var.h.setInterpolator(gf2.V);
            gj7Var.h.addListener(new so4(this, (byte) 27));
            cn.h3(gj7Var.H, 50L);
            this.a0 = i;
            e(f, i);
            return;
        }
        float f2 = this.W;
        int i6 = this.V;
        this.a0 = i6;
        e(f2, i6);
    }

    public final void k() {
        fi7 fi7Var;
        fi7 fi7Var2;
        gj7 gj7Var = this.g0;
        ji7 ji7Var = gj7Var.d;
        if (this.a == 0) {
            ui7 ui7Var = this.e;
            if (ui7Var.v - ui7Var.u <= pq7.v1(gj7Var.x).r4.c2.f()) {
                t6c t6cVar = ui7Var.W;
                if (t6cVar != null) {
                    fi7Var = ((eg2) t6cVar).getMessageObject();
                } else {
                    fi7Var = null;
                }
                fi7 a = a(fi7Var);
                if (ji7Var.d != null && ui7Var.w()) {
                    ji7Var.e = ui7Var.u;
                    ji7Var.f = ui7Var.v;
                    if (a != null) {
                        nx1 nx1Var = ji7Var.d;
                        if (nx1Var.m || (fi7Var2 = nx1Var.a) == null || fi7Var2.i1() != a.i1()) {
                            ji7Var.d = nx1.b(ji7Var.e, ji7Var.f, a);
                            gj7Var.b();
                        }
                    }
                }
                ui7Var.e(false);
            }
        }
    }

    public final void l(boolean z) {
        String str;
        int size;
        String M0;
        gj7 gj7Var = this.g0;
        TLRPC.User user = gj7Var.n;
        ji7 ji7Var = gj7Var.d;
        TLRPC.Chat chat = gj7Var.r;
        ni7 ni7Var = this.c;
        int i = this.a;
        if (i == 1) {
            hi7 hi7Var = ji7Var.b;
            if (hi7Var == null) {
                size = 0;
            } else {
                size = hi7Var.g.size();
            }
            ni7Var.b(xo6.G(size, "PreviewForwardMessagesCount", new Object[0]), z);
            if (!ji7Var.h) {
                if (ji7Var.m) {
                    if (user != null) {
                        M0 = xo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, j03.m(0, user.first_name, user.last_name));
                    } else if (hh2.T(chat) && !chat.megagroup) {
                        M0 = xo6.M0(2131750496, null);
                    } else {
                        M0 = xo6.M0(2131750495, null);
                    }
                } else if (user != null) {
                    M0 = xo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, j03.m(0, user.first_name, user.last_name));
                } else if (hh2.T(chat) && !chat.megagroup) {
                    M0 = xo6.M0(2131750499, null);
                } else {
                    M0 = xo6.M0(2131750498, null);
                }
            } else if (!ji7Var.k) {
                if (user != null) {
                    M0 = xo6.a0("ForwardPreviewSendersNameVisible", null, 2131750497, j03.m(0, user.first_name, user.last_name));
                } else if (hh2.T(chat) && !chat.megagroup) {
                    M0 = xo6.M0(2131750496, null);
                } else {
                    M0 = xo6.M0(2131750495, null);
                }
            } else if (user != null) {
                M0 = xo6.a0("ForwardPreviewSendersNameHidden", null, 2131750500, j03.m(0, user.first_name, user.last_name));
            } else if (hh2.T(chat) && !chat.megagroup) {
                M0 = xo6.M0(2131750499, null);
            } else {
                M0 = xo6.M0(2131750498, null);
            }
            ni7Var.a(M0, z);
        } else if (i == 0) {
            if (ji7Var.d != null && ji7Var.a.j) {
                ni7Var.b(xo6.M0(2131746443, null), z);
                ni7Var.a(xo6.M0(2131746442, null), z);
                return;
            }
            ni7Var.b(xo6.M0(2131748181, null), z);
            if (ji7Var.a.j) {
                str = xo6.M0(2131748182, null);
            } else {
                str = "";
            }
            ni7Var.a(str, z);
        } else if (i == 2) {
            ni7Var.b(xo6.M0(2131748184, null), z);
            ni7Var.a(xo6.M0(2131748185, null), z);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == 0) {
            cn.e0(this.f, new lq3(this, (byte) 29));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.f0 = true;
        this.O = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j();
        this.O = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int size;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        gj7 gj7Var = this.g0;
        gj7Var.w = z;
        this.d0 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.s;
        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(i, makeMeasureSpec);
        int i3 = this.d0;
        int measuredHeight = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
        Rect rect = this.U;
        this.d0 = Math.max(i3, measuredHeight + rect.top + rect.bottom);
        ((ViewGroup.MarginLayoutParams) this.f.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        boolean z2 = gj7Var.w;
        ac1 ac1Var = this.b;
        if (z2) {
            ac1Var.getLayoutParams().height = -1;
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).topMargin = cn.M(8.0f);
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).bottomMargin = cn.M(8.0f);
            ac1Var.getLayoutParams().width = (int) Math.min(View.MeasureSpec.getSize(i), Math.max(cn.M(340.0f), View.MeasureSpec.getSize(i) * 0.6f));
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = -1;
        } else {
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) ac1Var.getLayoutParams()).bottomMargin = 0;
            ac1Var.getLayoutParams().height = (View.MeasureSpec.getSize(i2) - cn.M(6.0f)) - this.d0;
            if (ac1Var.getLayoutParams().height < View.MeasureSpec.getSize(i2) * 0.5f) {
                ac1Var.getLayoutParams().height = (int) (View.MeasureSpec.getSize(i2) * 0.5f);
            }
            ac1Var.getLayoutParams().width = -1;
            actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams().height = View.MeasureSpec.getSize(i2) - ac1Var.getLayoutParams().height;
        }
        int size2 = (View.MeasureSpec.getSize(i2) + View.MeasureSpec.getSize(i)) << 16;
        if (this.e0 != size2) {
            for (int i4 = 0; i4 < this.r.f.size(); i4++) {
                fi7 fi7Var = (fi7) this.r.f.get(i4);
                if (gj7Var.w) {
                    size = ac1Var.getLayoutParams().width;
                } else {
                    size = View.MeasureSpec.getSize(i) - cn.M(16.0f);
                }
                fi7Var.e2 = size;
                fi7Var.S1 = false;
                fi7Var.M1 = true;
                lt ltVar = this.n;
                if (ltVar != null) {
                    ltVar.f();
                }
            }
            this.O = true;
        }
        this.e0 = size2;
        super.onMeasure(i, i2);
    }
}
