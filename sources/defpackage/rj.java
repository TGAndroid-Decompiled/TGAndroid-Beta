package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rj extends fj9 {
    public final hh j1;

    public rj(Context context, int i, g83 g83Var, hh hhVar) {
        super(1, g83Var, context, true);
        int i2;
        this.j1 = hhVar;
        this.u0 = false;
        this.t0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.N = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, k1f.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624181, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, k1f.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        js8.v(textView, 1, 24.0f);
        lxb.X(textView, nwb.j5, g83Var);
        if (i == 0) {
            textView.setText(kh6.M0(2131745855, null));
        } else if (i == 6) {
            textView.setText(kh6.M0(2131745857, null));
        } else if (i == 1) {
            textView.setText(kh6.M0(2131745854, null));
        } else if (i == 2) {
            textView.setText(kh6.M0(2131745858, null));
        } else if (i == 5) {
            textView.setText(kh6.M0(2131745856, null));
        } else if (i == 100) {
            textView.setText(kh6.M0(2131745894, null));
        }
        TextView l = js8.l(frameLayout, textView, k1f.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        l.setTextSize(1, 14.0f);
        lxb.X(l, nwb.r5, g83Var);
        op9.q(l, 1, null, 2131745881);
        frameLayout.addView(l, k1f.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.i1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        lxb.D(editTextBoldCursor, nwb.H6, g83Var);
        int i3 = nwb.G6;
        lxb.X(editTextBoldCursor, i3, g83Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        lxb.F(editTextBoldCursor, nwb.k6, nwb.l6, nwb.p7, g83Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(kh6.M0(2131745882, null));
        lxb.l(editTextBoldCursor, 30, i3, g83Var);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 20));
        frameLayout.addView(editTextBoldCursor, k1f.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(ewb.f(nwb.Di, 8.0f));
        frameLayout2.addView(view, k1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        lxb.X(textView2, nwb.Hi, g83Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        frameLayout2.addView(textView2, k1f.e(-2, -2, 17));
        this.h1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(kh6.M0(2131745872, null));
        w7f.a(frameLayout2);
        view.setOnClickListener(new w0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, k1f.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.O0 = true;
    }
}
