package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lj extends ci9 {
    public final bh j1;

    public lj(Context context, int i, b83 b83Var, bh bhVar) {
        super(1, b83Var, context, true);
        int i2;
        this.j1 = bhVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, n0f.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624181, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, n0f.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        er8.v(textView, 1, 24.0f);
        qwb.X(textView, svb.j5, b83Var);
        if (i == 0) {
            textView.setText(fg6.M0(2131745864, null));
        } else if (i == 6) {
            textView.setText(fg6.M0(2131745866, null));
        } else if (i == 1) {
            textView.setText(fg6.M0(2131745863, null));
        } else if (i == 2) {
            textView.setText(fg6.M0(2131745867, null));
        } else if (i == 5) {
            textView.setText(fg6.M0(2131745865, null));
        } else if (i == 100) {
            textView.setText(fg6.M0(2131745903, null));
        }
        TextView l = er8.l(frameLayout, textView, n0f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        qwb.X(l, svb.r5, b83Var);
        to9.q(l, 1, null, 2131745890);
        frameLayout.addView(l, n0f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        qwb.D(editTextBoldCursor, svb.H6, b83Var);
        int i3 = svb.G6;
        qwb.X(editTextBoldCursor, i3, b83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        qwb.F(editTextBoldCursor, svb.k6, svb.l6, svb.p7, b83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(fg6.M0(2131745891, null));
        qwb.l(editTextBoldCursor, 30, i3, b83Var);
        editTextBoldCursor.setCursorSize(ul.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 19));
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(jvb.f(svb.Di, 8.0f));
        frameLayout2.addView(view, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        qwb.X(textView2, svb.Hi, b83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        frameLayout2.addView(textView2, n0f.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(fg6.M0(2131745881, null));
        b7f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, n0f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
