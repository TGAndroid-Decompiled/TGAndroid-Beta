package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class l7d extends FrameLayout {
    public final k0c a;
    public final FrameLayout b;
    public final ad0 c;
    public final mf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final k7d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public l7d(k0c k0cVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new ad0((k0c) null);
        this.a = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, o6f.c(-1.0f, -1));
        int i = p0c.U6;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(i, k0cVar);
        int i2 = p0c.c6;
        tx9 X = p0c.X(u0, p0c.s(u02, p0c.u0(i2, k0cVar)), bm.M(32.0f), bm.M(32.0f));
        n1c M = r1c.M(i);
        n1c p = r1c.p(i, i2);
        frameLayout.setBackground(X);
        r1c.j(frameLayout, X, M, p, k0cVar);
        cdf.b(this, 0.02f, 1.2f);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        frameLayout.addView(mf0Var, o6f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, o6f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        k7d k7dVar = new k7d(this, context);
        this.h = k7dVar;
        frameLayout.addView(k7dVar, o6f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232042);
        r1c.s(imageView, p0c.x6, k0cVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, o6f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new wg(this, k0cVar, runnable, runnable2, (byte) 21));
    }

    public final void a(String str, TLRPC.User user) {
        long j;
        boolean z;
        TLRPC.User user2 = this.r;
        long j2 = 0;
        if (user2 == null) {
            j = 0;
        } else {
            j = user2.id;
        }
        if (user != null) {
            j2 = user.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = user;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        TLRPC.User user3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        k7d k7dVar = this.h;
        mf0 mf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            ad0 ad0Var = this.c;
            ad0Var.q(user4);
            mf0Var.g(this.r, ad0Var);
            textView.setText(moc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                k7dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            k7dVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable I = p0c.I(bm.M(34.0f), -1);
                this.e = I;
                r1c.x(mf0Var, I, p0c.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            mf0Var.setImageDrawable(new jp2(this.e, getContext().getResources().getDrawable(2131231841).mutate()));
            textView.setText(wi6.M0(2131742569, null));
            k7dVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            k7dVar.c(null, true);
        }
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout = this.b;
        int round = Math.round((getMeasuredHeight() - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k7d k7dVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k7dVar.getLayoutParams();
        int ceil = ((int) Math.ceil(k7dVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
