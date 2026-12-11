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
public final class mb7 extends FrameLayout implements nu7, bwb {
    public static final jb7 n;
    public static final jb7 r;
    public final int a;
    public final lf0 b;
    public final kua c;
    public final TextView d;
    public final zc0 e;
    public final iab f;
    public TLObject h;

    static {
        int i = jwb.y6;
        n = new jb7(2131232244, i);
        r = new jb7(2131231947, i);
    }

    public mb7(Context context) {
        super(context);
        int i;
        this.a = djc.t0;
        this.e = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(18.0f));
        kua kuaVar = new kua(context);
        this.c = kuaVar;
        kuaVar.setTextSize(16);
        kuaVar.setEllipsizeByGradient(!jh6.a0);
        kuaVar.setImportantForAccessibility(2);
        hxb.W(kuaVar, jwb.E8, null);
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kuaVar.setGravity(i);
        this.f = new iab(this);
        kuaVar.setDrawablePadding(am.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        hxb.X(textView, jwb.y6, null);
        textView.setGravity(jh6.a0 ? 5 : 3);
        if (jh6.a0) {
            addView(lf0Var, b1f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(kuaVar, b1f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, b1f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(lf0Var, b1f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(kuaVar, b1f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, b1f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        jb7 jb7Var;
        this.h = tLObject;
        nm a = this.f.a(tLObject, jwb.x0(null, jwb.z9, false), false);
        kua kuaVar = this.c;
        kuaVar.i(a);
        if (tLObject != null) {
            zc0 zc0Var = this.e;
            zc0Var.o(tLObject);
            this.b.n(vs5.m(this.a, 1, tLObject), "50_50", zc0Var, tLObject);
            kuaVar.l(px2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            kuaVar.setTranslationY(am.M(9.0f));
            return;
        }
        if (z) {
            jb7Var = r;
        } else {
            jb7Var = n;
        }
        textView.setText(TextUtils.concat(jb7Var.a(getContext(), null), jh6.O(i)));
        textView.setVisibility(0);
        kuaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == ru7.r5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, jwb.x0(null, jwb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        ru7.f(this.a).b(this, ru7.r5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        ru7.f(this.a).n(this, ru7.r5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = jh6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = j10.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        iab iabVar = this.f;
        if (iabVar != null) {
            try {
                nm nmVar = iabVar.a;
                if (nmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int x0 = jwb.x0(null, jwb.z9, false);
                    Integer num = nmVar.G;
                    if (num != null && num.intValue() != x0) {
                        nmVar.k(Integer.valueOf(x0));
                        kua kuaVar = this.c;
                        if (kuaVar != null) {
                            kuaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
