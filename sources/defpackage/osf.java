package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;
public final class osf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public osf(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                psf psfVar = (psf) obj;
                EditText editText = psfVar.a;
                TextView[] textViewArr = psfVar.R;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    psfVar.a();
                    psfVar.a();
                    Runnable runnable = psfVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        return;
                    }
                    return;
                }
                return;
            default:
                p5f p5fVar = (p5f) obj;
                int i2 = p5fVar.b.i.q;
                if (i2 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    oj0.e().b(false);
                    p5fVar.updateAppUpdateViews(i, true);
                    return;
                } else if (i2 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    oj0 e = oj0.e();
                    if (e.j) {
                        HttpGetFileTask httpGetFileTask = e.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e.j = false;
                        yv7.e().k(303, new Object[0]);
                    }
                    p5fVar.updateAppUpdateViews(i, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        nm.w2(g, "Telegram.apk", "application/vnd.android.package-archive", p5fVar.d, null, false);
                        return;
                    }
                    return;
                }
        }
    }
}
