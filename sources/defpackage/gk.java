package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gk extends kj9 {
    public final fi m1;

    public gk(Context context, int i, x73 x73Var, fi fiVar) {
        super(1, x73Var, context, true);
        int i2;
        this.m1 = fiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, nqh.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624198, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, nqh.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 24.0f);
        cke.X(textView, aje.d5, x73Var);
        if (i == 0) {
            textView.setText(ki6.M0(2131745753, null));
        } else if (i == 6) {
            textView.setText(ki6.M0(2131745755, null));
        } else if (i == 1) {
            textView.setText(ki6.M0(2131745752, null));
        } else if (i == 2) {
            textView.setText(ki6.M0(2131745756, null));
        } else if (i == 5) {
            textView.setText(ki6.M0(2131745754, null));
        } else if (i == 100) {
            textView.setText(ki6.M0(2131745792, null));
        }
        TextView m = vs8.m(frameLayout, textView, nqh.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        cke.X(m, aje.l5, x73Var);
        g59.p(m, 1, null, 2131745779);
        frameLayout.addView(m, nqh.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        cke.D(editTextBoldCursor, aje.B6, x73Var);
        int i3 = aje.A6;
        cke.X(editTextBoldCursor, i3, x73Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        cke.F(editTextBoldCursor, aje.e6, aje.f6, aje.j7, x73Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(ki6.M0(2131745780, null));
        cke.l(editTextBoldCursor, 30, i3, x73Var);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new s6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, nqh.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(sie.f(aje.xi, 8.0f));
        frameLayout2.addView(view, nqh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        cke.X(textView2, aje.Bi, x73Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        frameLayout2.addView(textView2, nqh.e(-2, -2, 17));
        this.k1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(ki6.M0(2131745770, null));
        cxh.a(frameLayout2);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, nqh.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
