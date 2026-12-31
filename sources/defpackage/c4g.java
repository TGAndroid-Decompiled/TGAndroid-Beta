package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;
public final class c4g implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;

    public c4g(Object obj, int i, byte b) {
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
                d4g d4gVar = (d4g) obj;
                EditText editText = d4gVar.a;
                TextView[] textViewArr = d4gVar.R;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    d4gVar.a();
                    d4gVar.a();
                    Runnable runnable = d4gVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        return;
                    }
                    return;
                }
                return;
            default:
                lhf lhfVar = (lhf) obj;
                int i2 = lhfVar.b.i.q;
                if (i2 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ij0.e().b(false);
                    lhfVar.updateAppUpdateViews(i, true);
                    return;
                } else if (i2 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    ij0 e = ij0.e();
                    if (e.j) {
                        HttpGetFileTask httpGetFileTask = e.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e.j = false;
                        ws7.e().k(303, new Object[0]);
                    }
                    lhfVar.updateAppUpdateViews(i, true);
                    return;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        pm.w2(g, "Telegram.apk", "application/vnd.android.package-archive", lhfVar.d, null, false);
                        return;
                    }
                    return;
                }
        }
    }
}
