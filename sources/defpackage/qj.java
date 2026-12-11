package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qj extends wi9 {
    public final gh j1;

    public qj(Context context, int i, e83 e83Var, gh ghVar) {
        super(1, e83Var, context, true);
        int i2;
        this.j1 = ghVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, b1f.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624181, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, b1f.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 24.0f);
        hxb.X(textView, jwb.j5, e83Var);
        if (i == 0) {
            textView.setText(jh6.M0(2131745847, null));
        } else if (i == 6) {
            textView.setText(jh6.M0(2131745849, null));
        } else if (i == 1) {
            textView.setText(jh6.M0(2131745846, null));
        } else if (i == 2) {
            textView.setText(jh6.M0(2131745850, null));
        } else if (i == 5) {
            textView.setText(jh6.M0(2131745848, null));
        } else if (i == 100) {
            textView.setText(jh6.M0(2131745886, null));
        }
        TextView l = zr8.l(frameLayout, textView, b1f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        hxb.X(l, jwb.r5, e83Var);
        gp9.q(l, 1, null, 2131745873);
        frameLayout.addView(l, b1f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        hxb.D(editTextBoldCursor, jwb.H6, e83Var);
        int i3 = jwb.G6;
        hxb.X(editTextBoldCursor, i3, e83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        hxb.F(editTextBoldCursor, jwb.k6, jwb.l6, jwb.p7, e83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(jh6.M0(2131745874, null));
        hxb.l(editTextBoldCursor, 30, i3, e83Var);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 21));
        frameLayout.addView(editTextBoldCursor, b1f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(awb.f(jwb.Di, 8.0f));
        frameLayout2.addView(view, b1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        hxb.X(textView2, jwb.Hi, e83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        frameLayout2.addView(textView2, b1f.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(jh6.M0(2131745864, null));
        n7f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, b1f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
