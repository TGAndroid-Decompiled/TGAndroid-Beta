package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class ekd extends Fragment implements v96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final jn8 a = new jn8();

    @Override
    public final void a(String str, r96 r96Var) {
        this.a.a(str, r96Var);
    }

    @Override
    public final r96 b(Class cls, String str) {
        return (r96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (r96 r96Var : ((Map) this.a.b).values()) {
            r96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (r96 r96Var : ((Map) this.a.b).values()) {
            r96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 5;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 3;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 2;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 4;
        for (r96 r96Var : ((Map) jn8Var.b).values()) {
            r96Var.onStop();
        }
    }
}
