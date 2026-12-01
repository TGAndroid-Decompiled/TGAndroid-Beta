package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j97 extends FrameLayout implements jr7, vsb {
    public static final g97 n;
    public static final g97 r;
    public final int a;
    public final ne0 b;
    public final dra c;
    public final TextView d;
    public final bc0 e;
    public final b7b f;
    public TLObject h;

    static {
        int i = ctb.y6;
        n = new g97(2131232242, i);
        r = new g97(2131231946, i);
    }

    public j97(Context context) {
        super(context);
        int i;
        this.a = bgc.t0;
        this.e = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        dra draVar = new dra(context);
        this.c = draVar;
        draVar.setTextSize(16);
        draVar.setEllipsizeByGradient(!ve6.a0);
        draVar.setImportantForAccessibility(2);
        aub.W(draVar, ctb.E8, null);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        draVar.setGravity(i);
        this.f = new b7b(this);
        draVar.setDrawablePadding(gl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        aub.X(textView, ctb.y6, null);
        textView.setGravity(ve6.a0 ? 5 : 3);
        if (ve6.a0) {
            addView(ne0Var, uxe.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(draVar, uxe.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, uxe.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(ne0Var, uxe.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(draVar, uxe.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, uxe.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        g97 g97Var;
        this.h = tLObject;
        tl a = this.f.a(tLObject, ctb.w0(null, ctb.z9, false), false);
        dra draVar = this.c;
        draVar.i(a);
        if (tLObject != null) {
            bc0 bc0Var = this.e;
            bc0Var.o(tLObject);
            this.b.n(jq5.m(this.a, 1, tLObject), "50_50", bc0Var, tLObject);
            draVar.l(pw2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            draVar.setTranslationY(gl.M(9.0f));
            return;
        }
        if (z) {
            g97Var = r;
        } else {
            g97Var = n;
        }
        textView.setText(TextUtils.concat(g97Var.a(getContext(), null), ve6.O(i)));
        textView.setVisibility(0);
        draVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == nr7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, ctb.w0(null, ctb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        nr7.f(this.a).b(this, nr7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        nr7.f(this.a).n(this, nr7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ve6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = m00.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        b7b b7bVar = this.f;
        if (b7bVar != null) {
            try {
                tl tlVar = b7bVar.a;
                if (tlVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = ctb.w0(null, ctb.z9, false);
                    Integer num = tlVar.G;
                    if (num != null && num.intValue() != w0) {
                        tlVar.k(Integer.valueOf(w0));
                        dra draVar = this.c;
                        if (draVar != null) {
                            draVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }
}
