package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class an2 extends LinearLayout {
    public final zm2 a;
    public final zm2 b;
    public final zm2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final bn2 f;

    public an2(bn2 bn2Var, Context context) {
        super(context);
        this.f = bn2Var;
        setOrientation(1);
        setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        zm2 zm2Var = new zm2(bn2Var, context);
        this.a = zm2Var;
        zm2Var.a(0);
        addView(zm2Var, que.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        zm2 zm2Var2 = new zm2(bn2Var, context);
        this.b = zm2Var2;
        zm2Var2.a(1);
        addView(zm2Var2, que.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        zm2 zm2Var3 = new zm2(bn2Var, context);
        this.c = zm2Var3;
        zm2Var3.a(2);
        addView(zm2Var3, que.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, que.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(sc6.M0(2131747384, null).toUpperCase());
        textView.setTypeface(gl.o());
        linearLayout.addView(textView, que.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(pqb.b0(gl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(sc6.M0(2131751311, null), 6);
        editTextBoldCursor.setTypeface(gl.o());
        editTextBoldCursor.addTextChangedListener(new b28(this));
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new lh((byte) 3));
        linearLayout.addView(editTextBoldCursor, que.o(72, 36));
    }
}
