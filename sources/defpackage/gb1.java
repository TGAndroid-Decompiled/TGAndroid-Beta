package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class gb1 implements OnFailureListener {
    public final byte a;
    public final ib1 b;

    public gb1(ib1 ib1Var, byte b) {
        this.a = b;
        this.b = ib1Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        ib1 ib1Var = this.b;
        switch (b) {
            case 0:
                ed4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                ib1Var.a(sb.toString());
                return;
            default:
                ed4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                ib1Var.a(sb2.toString());
                return;
        }
    }
}
