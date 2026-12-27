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
public final class j0f extends FrameLayout {
    public final krd a;
    public final FrameLayout b;
    public final je0 c;
    public final vg0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final i0f h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public j0f(krd krdVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new je0((krd) null);
        this.a = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, tzg.c(-1.0f, -1));
        int i = ord.U6;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(i, krdVar);
        int i2 = ord.c6;
        e4a X = ord.X(u0, ord.s(u02, ord.u0(i2, krdVar)), an.M(32.0f), an.M(32.0f));
        msd M = qsd.M(i);
        msd p = qsd.p(i, i2);
        frameLayout.setBackground(X);
        qsd.j(frameLayout, X, M, p, krdVar);
        m6h.b(this, 0.02f, 1.2f);
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(18.0f));
        frameLayout.addView(vg0Var, tzg.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.A6, krdVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        i0f i0fVar = new i0f(this, context);
        this.h = i0fVar;
        frameLayout.addView(i0fVar, tzg.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232043);
        qsd.s(imageView, ord.x6, krdVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new wh(this, krdVar, runnable, runnable2, (byte) 21));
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
        i0f i0fVar = this.h;
        vg0 vg0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            je0 je0Var = this.c;
            je0Var.q(user4);
            vg0Var.g(this.r, je0Var);
            textView.setText(zfe.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                i0fVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            i0fVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable I = ord.I(an.M(34.0f), -1);
                this.e = I;
                qsd.x(vg0Var, I, ord.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            vg0Var.setImageDrawable(new kr2(this.e, getContext().getResources().getDrawable(2131231842).mutate()));
            textView.setText(qo6.M0(2131742541, null));
            i0fVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            i0fVar.c(null, true);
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
        i0f i0fVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i0fVar.getLayoutParams();
        int ceil = ((int) Math.ceil(i0fVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
