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
public final class g1d extends FrameLayout {
    public final hvb a;
    public final FrameLayout b;
    public final pc0 c;
    public final bf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final f1d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public g1d(hvb hvbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new pc0((hvb) null);
        this.a = hvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, j0f.c(-1.0f, -1));
        int i = lvb.a7;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(i, hvbVar);
        int i2 = lvb.i6;
        fg0 Z = lvb.Z(v0, lvb.v(v02, lvb.v0(i2, hvbVar)), pl.M(32.0f), pl.M(32.0f));
        fwb M = jwb.M(i);
        fwb p = jwb.p(i, i2);
        frameLayout.setBackground(Z);
        jwb.j(frameLayout, Z, M, p, hvbVar);
        x6f.b(this, 0.02f, 1.2f);
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setRoundRadius(pl.M(18.0f));
        frameLayout.addView(bf0Var, j0f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, lvb.G6, hvbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pl.o());
        frameLayout.addView(textView, j0f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        f1d f1dVar = new f1d(this, context);
        this.h = f1dVar;
        frameLayout.addView(f1dVar, j0f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232036);
        jwb.s(imageView, lvb.D6, hvbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new kg(this, hvbVar, runnable, runnable2, (byte) 21));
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
        f1d f1dVar = this.h;
        bf0 bf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            pc0 pc0Var = this.c;
            pc0Var.q(user4);
            bf0Var.g(this.r, pc0Var);
            textView.setText(bjc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                f1dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            f1dVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = lvb.K(pl.M(34.0f), -1);
                this.e = K;
                jwb.x(bf0Var, K, lvb.Fi, this.a, PorterDuff.Mode.SRC_IN);
            }
            bf0Var.setImageDrawable(new qo2(this.e, getContext().getResources().getDrawable(2131231836).mutate()));
            textView.setText(ag6.M0(2131742690, null));
            f1dVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            f1dVar.c(null, true);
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
        f1d f1dVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f1dVar.getLayoutParams();
        int ceil = ((int) Math.ceil(f1dVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
