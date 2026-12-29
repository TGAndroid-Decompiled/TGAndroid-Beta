package defpackage;

import java.io.File;
public final class vh4 extends y56 implements vw4 {
    public final byte b;
    public final Object c;

    public vh4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = wh4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    wh4.d.remove(file.getAbsolutePath());
                }
                return a8f.a;
            case 1:
                ((al5) this.c).dispose();
                return a8f.a;
            case 2:
                File file2 = (File) ((du8) this.c).invoke();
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
                return xig.c((oif) this.c);
        }
    }
}
