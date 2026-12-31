package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;
public abstract class ms {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) ns.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
