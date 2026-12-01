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
public final class i97 extends FrameLayout implements gr7, ssb {
    public static final f97 n;
    public static final f97 r;
    public final int a;
    public final ne0 b;
    public final ara c;
    public final TextView d;
    public final bc0 e;
    public final y6b f;
    public TLObject h;

    static {
        int i = zsb.y6;
        n = new f97(2131232242, i);
        r = new f97(2131231946, i);
    }

    public i97(Context context) {
        super(context);
        int i;
        this.a = yfc.t0;
        this.e = new bc0((vsb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(18.0f));
        ara araVar = new ara(context);
        this.c = araVar;
        araVar.setTextSize(16);
        araVar.setEllipsizeByGradient(!ue6.a0);
        araVar.setImportantForAccessibility(2);
        xtb.W(araVar, zsb.E8, null);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        araVar.setGravity(i);
        this.f = new y6b(this);
        araVar.setDrawablePadding(gl.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        xtb.X(textView, zsb.y6, null);
        textView.setGravity(ue6.a0 ? 5 : 3);
        if (ue6.a0) {
            addView(ne0Var, rxe.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(araVar, rxe.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, rxe.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(ne0Var, rxe.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(araVar, rxe.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, rxe.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        f97 f97Var;
        this.h = tLObject;
        tl a = this.f.a(tLObject, zsb.w0(null, zsb.z9, false), false);
        ara araVar = this.c;
        araVar.i(a);
        if (tLObject != null) {
            bc0 bc0Var = this.e;
            bc0Var.o(tLObject);
            this.b.n(iq5.m(this.a, 1, tLObject), "50_50", bc0Var, tLObject);
            araVar.l(pw2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            araVar.setTranslationY(gl.M(9.0f));
            return;
        }
        if (z) {
            f97Var = r;
        } else {
            f97Var = n;
        }
        textView.setText(TextUtils.concat(f97Var.a(getContext(), null), ue6.O(i)));
        textView.setVisibility(0);
        araVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == kr7.p5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, zsb.w0(null, zsb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        kr7.f(this.a).b(this, kr7.p5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        kr7.f(this.a).n(this, kr7.p5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = ue6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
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
        y6b y6bVar = this.f;
        if (y6bVar != null) {
            try {
                tl tlVar = y6bVar.a;
                if (tlVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int w0 = zsb.w0(null, zsb.z9, false);
                    Integer num = tlVar.G;
                    if (num != null && num.intValue() != w0) {
                        tlVar.k(Integer.valueOf(w0));
                        ara araVar = this.c;
                        if (araVar != null) {
                            araVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }
}
