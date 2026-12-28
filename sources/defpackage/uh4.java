package defpackage;

import java.io.File;
public final class uh4 extends x56 implements uw4 {
    public final byte b;
    public final Object c;

    public uh4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = vh4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    vh4.d.remove(file.getAbsolutePath());
                }
                return j4f.a;
            case 1:
                ((yk5) this.c).dispose();
                return j4f.a;
            case 2:
                File file2 = (File) ((ls8) this.c).invoke();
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
                return efg.c((ref) this.c);
        }
    }
}
