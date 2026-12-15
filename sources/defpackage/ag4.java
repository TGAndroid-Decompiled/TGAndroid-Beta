package defpackage;

import java.io.OutputStreamWriter;
public final class ag4 implements Runnable {
    public final byte a;
    public final Throwable b;

    public ag4(Throwable th, byte b) {
        this.a = b;
        this.b = th;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        Throwable th = this.b;
        switch (b) {
            case 0:
                try {
                    OutputStreamWriter outputStreamWriter = cg4.j().a;
                    outputStreamWriter.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + th + "\n");
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    for (int i2 = 0; i2 < stackTrace.length; i2++) {
                        OutputStreamWriter outputStreamWriter2 = cg4.j().a;
                        outputStreamWriter2.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTrace[i2] + "\n");
                    }
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        OutputStreamWriter outputStreamWriter3 = cg4.j().a;
                        outputStreamWriter3.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: Caused by " + cause + "\n");
                        StackTraceElement[] stackTrace2 = cause.getStackTrace();
                        while (i < stackTrace2.length) {
                            OutputStreamWriter outputStreamWriter4 = cg4.j().a;
                            outputStreamWriter4.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTrace2[i] + "\n");
                            i++;
                        }
                    }
                    cg4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                try {
                    OutputStreamWriter outputStreamWriter5 = cg4.j().a;
                    outputStreamWriter5.write(cg4.j().b.format(System.currentTimeMillis()) + " FATAL/tmessages: " + th + "\n");
                    StackTraceElement[] stackTrace3 = th.getStackTrace();
                    for (int i3 = 0; i3 < stackTrace3.length; i3++) {
                        OutputStreamWriter outputStreamWriter6 = cg4.j().a;
                        outputStreamWriter6.write(cg4.j().b.format(System.currentTimeMillis()) + " FATAL/tmessages: \tat " + stackTrace3[i3] + "\n");
                    }
                    Throwable cause2 = th.getCause();
                    if (cause2 != null) {
                        OutputStreamWriter outputStreamWriter7 = cg4.j().a;
                        outputStreamWriter7.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: Caused by " + cause2 + "\n");
                        StackTraceElement[] stackTrace4 = cause2.getStackTrace();
                        while (i < stackTrace4.length) {
                            OutputStreamWriter outputStreamWriter8 = cg4.j().a;
                            outputStreamWriter8.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTrace4[i] + "\n");
                            i++;
                        }
                    }
                    cg4.j().a.flush();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                boolean z = o21.a;
                return;
        }
    }
}
