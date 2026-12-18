package defpackage;
public abstract class v3e {
    public static final Object a = new Object();
    public static int b;
    public static boolean c;

    public static void a() {
        synchronized (a) {
            if (c) {
                return;
            }
            c = true;
            Thread thread = new Thread(new f5b((byte) 24), "widget-engine-memory");
            thread.setDaemon(true);
            thread.start();
        }
    }
}
