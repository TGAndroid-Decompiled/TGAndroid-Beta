package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class so2 extends LinearLayout {
    public final qo2 a;
    public final qo2 b;
    public final qo2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final to2 f;

    public so2(to2 to2Var, Context context) {
        super(context);
        this.f = to2Var;
        setOrientation(1);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        qo2 qo2Var = new qo2(to2Var, context);
        this.a = qo2Var;
        qo2Var.a(0);
        addView(qo2Var, k1f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        qo2 qo2Var2 = new qo2(to2Var, context);
        this.b = qo2Var2;
        qo2Var2.a(1);
        addView(qo2Var2, k1f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        qo2 qo2Var3 = new qo2(to2Var, context);
        this.c = qo2Var3;
        qo2Var3.a(2);
        addView(qo2Var3, k1f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, k1f.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(kh6.M0(2131747331, null).toUpperCase());
        textView.setTypeface(bm.o());
        linearLayout.addView(textView, k1f.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(nwb.b0(bm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(kh6.M0(2131751312, null), 6);
        editTextBoldCursor.setTypeface(bm.o());
        editTextBoldCursor.addTextChangedListener(new ro2(this));
        editTextBoldCursor.setOnFocusChangeListener(new cu0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new gi((byte) 3));
        linearLayout.addView(editTextBoldCursor, k1f.o(72, 36));
    }
}
