package defpackage;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.Locale;
public abstract class ebf {
    public static boolean a(LinearLayout linearLayout, MotionEvent motionEvent, int i) {
        float f = i;
        if (motionEvent.getX() >= f && motionEvent.getY() >= f && motionEvent.getX() <= linearLayout.getWidth() - i && motionEvent.getY() <= linearLayout.getHeight() - i) {
            return true;
        }
        return false;
    }

    public static boolean b(String str, String str2) {
        String lowerCase;
        if (!TextUtils.isEmpty(str2)) {
            if (str != null) {
                Locale locale = Locale.ROOT;
                String lowerCase2 = str.toLowerCase(locale);
                if (str2 == null) {
                    lowerCase = "";
                } else {
                    lowerCase = str2.toLowerCase(locale);
                }
                String trim = lowerCase.trim();
                if (!trim.isEmpty()) {
                    for (int i = 0; i < lowerCase2.length(); i++) {
                        if ((i == 0 || Character.isWhitespace(lowerCase2.charAt(i - 1))) && lowerCase2.startsWith(trim, i)) {
                            return true;
                        }
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
