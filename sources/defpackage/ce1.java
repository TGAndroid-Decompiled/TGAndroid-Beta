package defpackage;

import com.google.android.gms.tasks.OnFailureListener;
public final class ce1 implements OnFailureListener {
    public final byte a;
    public final ee1 b;

    public ce1(ee1 ee1Var, byte b) {
        this.a = b;
        this.b = ee1Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        byte b = this.a;
        String str = "MSG_NULL";
        ee1 ee1Var = this.b;
        switch (b) {
            case 0:
                mk4.e("CaptchaController: getTasksClient failure", exc);
                StringBuilder sb = new StringBuilder("RECAPTCHA_FAILED_GETCLIENT_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb.append(str);
                ee1Var.a(sb.toString());
                return;
            default:
                mk4.e("CaptchaController: executeTask failure", exc);
                StringBuilder sb2 = new StringBuilder("RECAPTCHA_FAILED_TASK_EXCEPTION_");
                if (exc == null) {
                    str = "NULL";
                } else if (exc.getMessage() != null) {
                    str = exc.getMessage().replaceAll(" ", "_").toUpperCase();
                }
                sb2.append(str);
                ee1Var.a(sb2.toString());
                return;
        }
    }
}
