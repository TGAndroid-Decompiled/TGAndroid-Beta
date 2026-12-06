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
public final class ta7 extends FrameLayout implements ut7, kvb {
    public static final qa7 n;
    public static final qa7 r;
    public final int a;
    public final gf0 b;
    public final tta c;
    public final TextView d;
    public final uc0 e;
    public final r9b f;
    public TLObject h;

    static {
        int i = svb.y6;
        n = new qa7(2131232242, i);
        r = new qa7(2131231946, i);
    }

    public ta7(Context context) {
        super(context);
        int i;
        this.a = uic.t0;
        this.e = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.b = gf0Var;
        gf0Var.setRoundRadius(ul.M(18.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setEllipsizeByGradient(!fg6.a0);
        ttaVar.setImportantForAccessibility(2);
        qwb.W(ttaVar, svb.E8, null);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ttaVar.setGravity(i);
        this.f = new r9b(this);
        ttaVar.setDrawablePadding(ul.M(3.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 13.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        qwb.X(textView, svb.y6, null);
        textView.setGravity(fg6.a0 ? 5 : 3);
        if (fg6.a0) {
            addView(gf0Var, n0f.d(34, 34.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
            addView(ttaVar, n0f.d(-2, -2.0f, 53, 8.0f, 5.33f, 55.0f, 0.0f));
            addView(textView, n0f.d(-2, -2.0f, 53, 13.0f, 19.0f, 55.0f, 0.0f));
            return;
        }
        addView(gf0Var, n0f.d(34, 34.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        addView(ttaVar, n0f.d(-2, -2.0f, 51, 55.0f, 5.33f, 8.0f, 0.0f));
        addView(textView, n0f.d(-2, -2.0f, 51, 55.0f, 19.0f, 13.0f, 0.0f));
    }

    public final void a(TLObject tLObject, int i, boolean z) {
        qa7 qa7Var;
        this.h = tLObject;
        hm a = this.f.a(tLObject, svb.x0(null, svb.z9, false), false);
        tta ttaVar = this.c;
        ttaVar.i(a);
        if (tLObject != null) {
            uc0 uc0Var = this.e;
            uc0Var.o(tLObject);
            this.b.n(sr5.m(this.a, 1, tLObject), "50_50", uc0Var, tLObject);
            ttaVar.l(nx2.o(tLObject), false);
        }
        TextView textView = this.d;
        if (i <= 0) {
            textView.setVisibility(8);
            ttaVar.setTranslationY(ul.M(9.0f));
            return;
        }
        if (z) {
            qa7Var = r;
        } else {
            qa7Var = n;
        }
        textView.setText(TextUtils.concat(qa7Var.a(getContext(), null), fg6.O(i)));
        textView.setVisibility(0);
        ttaVar.setTranslationY(0.0f);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z9));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.User user;
        if (i == yt7.r5) {
            TLRPC.User user2 = (TLRPC.User) objArr[0];
            TLObject tLObject = this.h;
            if (tLObject instanceof TLRPC.User) {
                user = (TLRPC.User) tLObject;
            } else {
                user = null;
            }
            if (user != null && user2 != null && user.id == user2.id) {
                this.h = user2;
                this.c.i(this.f.a(user2, svb.x0(null, svb.z9, false), true));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.a.a();
        yt7.f(this.a).b(this, yt7.r5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a.b();
        yt7.f(this.a).n(this, yt7.r5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String a0 = fg6.a0("AccDescrPersonHasSeen", null, 2131754807, this.c.getText());
        TextView textView = this.d;
        if (textView.getVisibility() == 0) {
            StringBuilder l = f10.l(a0, " ");
            l.append((Object) textView.getText());
            a0 = l.toString();
        }
        accessibilityNodeInfo.setText(a0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        boolean z;
        r9b r9bVar = this.f;
        if (r9bVar != null) {
            try {
                hm hmVar = r9bVar.a;
                if (hmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int x0 = svb.x0(null, svb.z9, false);
                    Integer num = hmVar.G;
                    if (num != null && num.intValue() != x0) {
                        hmVar.k(Integer.valueOf(x0));
                        tta ttaVar = this.c;
                        if (ttaVar != null) {
                            ttaVar.invalidate();
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
