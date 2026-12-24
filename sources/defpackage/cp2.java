package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class cp2 extends LinearLayout {
    public final ap2 a;
    public final ap2 b;
    public final ap2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final dp2 f;

    public cp2(dp2 dp2Var, Context context) {
        super(context);
        this.f = dp2Var;
        setOrientation(1);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        ap2 ap2Var = new ap2(dp2Var, context);
        this.a = ap2Var;
        ap2Var.a(0);
        addView(ap2Var, o6f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        ap2 ap2Var2 = new ap2(dp2Var, context);
        this.b = ap2Var2;
        ap2Var2.a(1);
        addView(ap2Var2, o6f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        ap2 ap2Var3 = new ap2(dp2Var, context);
        this.c = ap2Var3;
        ap2Var3.a(2);
        addView(ap2Var3, o6f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, o6f.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(wi6.M0(2131747258, null).toUpperCase());
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, o6f.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(p0c.Z(bm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(wi6.M0(2131751310, null), 6);
        editTextBoldCursor.setTypeface(bm.o());
        editTextBoldCursor.addTextChangedListener(new bp2(this));
        editTextBoldCursor.setOnFocusChangeListener(new yt0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new gi((byte) 3));
        linearLayout.addView(editTextBoldCursor, o6f.o(72, 36));
    }
}
