package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;
public abstract class qr {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) rr.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
