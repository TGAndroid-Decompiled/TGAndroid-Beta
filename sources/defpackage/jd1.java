package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class jd1 implements OnFailureListener {
    public final byte a;
    public final ld1 b;

    public jd1(ld1 ld1Var, byte b) {
        this.a = b;
        this.b = ld1Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        ld1 ld1Var = this.b;
        switch (b) {
            case 0:
                pj4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                ld1Var.a(sb.toString());
                return;
            default:
                pj4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                ld1Var.a(sb2.toString());
                return;
        }
    }
}
