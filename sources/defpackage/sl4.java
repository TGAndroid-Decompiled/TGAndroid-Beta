package defpackage;

import java.io.File;
public final class sl4 extends ac6 implements y05 {
    public final byte b;
    public final Object c;

    public sl4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = tl4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    tl4.d.remove(file.getAbsolutePath());
                }
                return etc.a;
            case 1:
                ((rq5) this.c).dispose();
                return etc.a;
            case 2:
                File file2 = (File) ((a09) this.c).invoke();
                String name = file2.getName();
                name.getClass();
                String str = "";
                int lastIndexOf = name.lastIndexOf(46, name.length() - 1);
                if (lastIndexOf != -1) {
                    str = name.substring(lastIndexOf + 1, name.length());
                }
                if (str.equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    absoluteFile.getClass();
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                return h4e.c((m3d) this.c);
        }
    }
}
