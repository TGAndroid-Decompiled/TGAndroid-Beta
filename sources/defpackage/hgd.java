package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;
public final class hgd implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public hgd(Object obj, int i, byte b) {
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
                igd igdVar = (igd) obj;
                EditText editText = igdVar.a;
                TextView[] textViewArr = igdVar.R;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    igdVar.a();
                    igdVar.a();
                    Runnable runnable = igdVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        return;
                    }
                    return;
                }
                return;
            default:
                mtc mtcVar = (mtc) obj;
                int i2 = mtcVar.b.i.q;
                if (i2 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    kj0.e().b(false);
                    mtcVar.updateAppUpdateViews(i, true);
                    return;
                } else if (i2 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    kj0 e = kj0.e();
                    if (e.j) {
                        HttpGetFileTask httpGetFileTask = e.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e.j = false;
                        v18.e().k(299, new Object[0]);
                    }
                    mtcVar.updateAppUpdateViews(i, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        cm.v2(g, "Telegram.apk", "application/vnd.android.package-archive", mtcVar.d, null, false);
                        return;
                    }
                    return;
                }
        }
    }
}
